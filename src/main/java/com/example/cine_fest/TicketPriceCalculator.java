package com.example.cine_fest;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class TicketPriceCalculator {
    public BigDecimal calcualteFinalPrice(FestivalTicket ticket) {
        BigDecimal calculatedPrice;
        if (ticket instanceof StandardTicket st) {
            boolean has3DShow = st.selectedShows().stream().anyMatch(MovieShow::is3D);
            calculatedPrice = st.getBasePrice();
            if (has3DShow) {
                calculatedPrice = calculatedPrice.add(new BigDecimal("15.00"));
            }
        } else if (ticket instanceof VIPPass vip) {
            BigDecimal basePlusCatering = vip.getBasePrice().add(vip.cateringSurcharge());
            calculatedPrice = basePlusCatering.multiply(new BigDecimal("1.23"));
        } else {
            throw new IllegalStateException("Unsupported ticket type: " + ticket.getClass());
        }
        BigDecimal finalPrice = calculatedPrice.setScale(2, RoundingMode.HALF_UP);
        String summary = """
                🎫 PODSUMOWANIE BILETU
                Miejsce: %s
                Kwota do zapłaty: %s PLN
                """.formatted(ticket.getSeat(), finalPrice);
        System.out.println(summary);
        return finalPrice;

    }
}
