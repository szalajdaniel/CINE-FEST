package com.example.cine_fest;

import com.example.cine_fest.task3.CinemaStaff;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.math.BigDecimal;
import java.util.List;

@SpringBootApplication
public class CineFestApplication {

	public static void main(String[] args) {
		MovieShow film1 = new MovieShow("Shrek", 4.5, true);
		MovieShow film2 = new MovieShow("Reksio", 3.0, false);

		FestivalTicket standard = new StandardTicket(
				new BigDecimal("35.00"), "A12", List.of(film1, film2)
		);

		FestivalTicket vip = new VIPPass(
				new BigDecimal("300.00"), "VIP", new BigDecimal("60.00"), true
		);

		TicketPriceCalculator calculator = new TicketPriceCalculator();
		calculator.calcualteFinalPrice(standard);
		calculator.calcualteFinalPrice(vip);

//Program wypisze false, ponieważ w Javie kopia referencji przekazywana jest przez wartość (Pass-by-Value) na Stosie, co
// oznacza, że przypisanie nowo utworzonego na Stercie obiektu do lokalnej zmiennej wewnątrz metody nie zmienia
// oryginalnego obiektu z metody main.
		CinemaStaff staff = new CinemaStaff("Jan", 4, false);
		modifyStaff(staff);
		System.out.println(staff.isOnDuty());

		String r1 = "FESTIVAL-2026";
		String r2 = "FESTIVAL" + "-2026";
		String p = "FESTIVAL";
		String r3 = p + "-2026";
		String r4 = new String("FESTIVAL-2026").intern();
//Porównania r1 == r2 oraz r1 == r4 wypiszą true (kompilator i metoda .intern() wymuszają użycie tej samej referencji ze
// String Pool), natomiast r1 == r3 wypisze false, gdyż łączenie literału ze zmienną w czasie działania programu tworzy
// zupełnie nowy, niezależny obiekt na Stercie.
		System.out.println(r1 == r2); // true
		System.out.println(r1 == r3); // false
		System.out.println(r1 == r4); // true
	}

	public static void modifyStaff(CinemaStaff s) {
		s = CinemaStaff.builder()
				.name(s.getName())
				.skillLevel(s.getSkillLevel())
				.onDuty(true)
				.build();
	}



}
