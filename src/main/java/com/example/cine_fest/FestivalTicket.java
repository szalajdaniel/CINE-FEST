package com.example.cine_fest;

import java.math.BigDecimal;

public sealed interface FestivalTicket permits StandardTicket, VIPPass{
    BigDecimal getBasePrice();
    String getSeat();
}
