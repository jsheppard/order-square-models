package com.sbsolutions.square.models;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import com.squareup.square.types.Order;
import com.squareup.square.types.OrderLineItem;
import com.squareup.square.types.OrderLineItemDiscount;
import com.squareup.square.types.OrderLineItemTax;
import com.squareup.square.types.Location;
import com.squareup.square.types.Payment;

public class SquareDataConverter {

    public static LocationData convertLocation(Location location) {
        return new LocationData(
            location.getId().orElse(null),
            location.getName().orElse(null),
            formatAddress(location),
            location.getTimezone().orElse(null),
            location.getPhoneNumber().orElse(null)
        );
    }

    public static OrderData convertOrder(Order order) {
        ZonedDateTime orderDate = parseDateTime(order.getCreatedAt());
        if (orderDate == null) {
            System.err.println("createdAt not available for order " + order.getId().orElse("UNKNOWN") + ", trying updatedAt");
            orderDate = parseDateTime(order.getUpdatedAt());
        }

        BigDecimal processingFees = extractProcessingFees(order);

        // Calculate line items total (true gross sales before taxes)
        BigDecimal lineItemsTotal = BigDecimal.ZERO;
        if (order.getLineItems().isPresent()) {
            for (com.squareup.square.types.OrderLineItem item : order.getLineItems().get()) {
                lineItemsTotal = lineItemsTotal.add(convertMoneyToDecimal(item.getTotalMoney()));
            }
        }

        // Extract total taxes
        BigDecimal totalTaxes = convertMoneyToDecimal(order.getTotalTaxMoney());

        return new OrderData(
            order.getId().orElse(null),
            orderDate,
            order.getState().map(Object::toString).orElse("UNKNOWN"),
            convertMoneyToDecimal(order.getTotalMoney()),
            lineItemsTotal,
            totalTaxes,
            processingFees,
            order.getCustomerId().isPresent() ? convertCustomer(order) : null,
            convertLineItems(order.getLineItems()),
            convertDiscounts(order.getDiscounts()),
            convertTaxes(order.getTaxes())
        );
    }

    public static PaymentData convertPayment(Payment payment) {
        BigDecimal processingFee = BigDecimal.ZERO;
        if (payment.getProcessingFee().isPresent()) {
            java.util.List<com.squareup.square.types.ProcessingFee> fees =
                payment.getProcessingFee().get();
            for (com.squareup.square.types.ProcessingFee fee : fees) {
                processingFee = processingFee.add(
                    convertMoneyToDecimal(fee.getAmountMoney())
                );
            }
        }

        return new PaymentData(
            payment.getId().orElse(null),
            payment.getOrderId().orElse(null),
            parseDateTime(payment.getCreatedAt()),
            convertMoneyToDecimal(payment.getAmountMoney()),
            processingFee
        );
    }

    private static BigDecimal extractProcessingFees(Order order) {
        return BigDecimal.ZERO;
    }

    private static CustomerData convertCustomer(Order order) {
        return new CustomerData(
            order.getCustomerId().orElse(null),
            null,
            null,
            null,
            null,
            null,
            null,
            null
        );
    }

    private static List<LineItemData> convertLineItems(java.util.Optional<List<OrderLineItem>> lineItems) {
        List<LineItemData> result = new ArrayList<>();
        if (lineItems.isPresent()) {
            for (OrderLineItem item : lineItems.get()) {
                result.add(new LineItemData(
                    item.getName().orElse("Unknown"),
                    item.getQuantity() != null ? item.getQuantity() : "1",
                    null,
                    convertMoneyToDecimal(item.getTotalMoney()),
                    item.getNote().orElse(null),
                    item.getCatalogObjectId().orElse(null)
                ));
            }
        }
        return result;
    }

    private static List<DiscountData> convertDiscounts(java.util.Optional<List<OrderLineItemDiscount>> discounts) {
        List<DiscountData> result = new ArrayList<>();
        if (discounts.isPresent()) {
            for (OrderLineItemDiscount discount : discounts.get()) {
                result.add(new DiscountData(
                    discount.getName().orElse("Discount"),
                    convertMoneyToDecimal(discount.getAmountMoney()),
                    discount.getType().map(Object::toString).orElse("UNKNOWN"),
                    discount.getUid().orElse(null),
                    discount.getScope().map(Object::toString).orElse("ORDER")
                ));
            }
        }
        return result;
    }

    private static List<TaxData> convertTaxes(java.util.Optional<List<OrderLineItemTax>> taxes) {
        List<TaxData> result = new ArrayList<>();
        if (taxes.isPresent()) {
            for (OrderLineItemTax tax : taxes.get()) {
                result.add(new TaxData(
                    tax.getName().orElse("Tax"),
                    convertMoneyToDecimal(tax.getAppliedMoney()),
                    tax.getType().map(Object::toString).orElse("UNKNOWN"),
                    tax.getUid().orElse(null),
                    tax.getScope().map(Object::toString).orElse("ORDER"),
                    tax.getPercentage().orElse(null) != null ? new BigDecimal(tax.getPercentage().get()) : null
                ));
            }
        }
        return result;
    }

    public static BigDecimal convertMoneyToDecimal(java.util.Optional<com.squareup.square.types.Money> money) {
        return money
            .flatMap(m -> m.getAmount())
            .map(cents -> BigDecimal.valueOf(cents).divide(BigDecimal.valueOf(100)))
            .orElse(BigDecimal.ZERO);
    }

    private static ZonedDateTime parseDateTime(java.util.Optional<String> dateTimeStr) {
        if (dateTimeStr.isEmpty()) {
            return null;
        }
        String dateStr = dateTimeStr.get();
        if (dateStr == null || dateStr.trim().isEmpty()) {
            System.err.println("Date string is null or empty");
            return null;
        }
        try {
            return ZonedDateTime.parse(dateStr, DateTimeFormatter.ISO_OFFSET_DATE_TIME);
        } catch (Exception e) {
            try {
                return ZonedDateTime.parse(dateStr, DateTimeFormatter.ISO_INSTANT);
            } catch (Exception e2) {
                System.err.println("Failed to parse date: '" + dateStr + "' (length: " + dateStr.length() + ")");
                e2.printStackTrace();
                return null;
            }
        }
    }

    private static String formatAddress(Location location) {
        StringBuilder address = new StringBuilder();
        if (location.getAddress().isPresent()) {
            var addr = location.getAddress().get();
            if (addr.getAddressLine1().isPresent()) {
                address.append(addr.getAddressLine1().get());
            }
            if (addr.getAddressLine2().isPresent()) {
                if (address.length() > 0) address.append(", ");
                address.append(addr.getAddressLine2().get());
            }
            if (addr.getAddressLine3().isPresent()) {
                if (address.length() > 0) address.append(", ");
                address.append(addr.getAddressLine3().get());
            }
        }
        return address.length() > 0 ? address.toString() : null;
    }
}
