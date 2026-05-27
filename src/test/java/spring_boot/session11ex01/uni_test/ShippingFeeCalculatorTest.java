package spring_boot.session11ex01.uni_test;

import org.junit.jupiter.api.Test;
import spring_boot.session11ex01.ShippingFeeCalculator;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

public class ShippingFeeCalculatorTest {
    private final ShippingFeeCalculator calculator = new ShippingFeeCalculator();

    @Test
    void shouldCalculateFeeForWeightLessThanOrEqualOneKg() {
        double fee = calculator.calculateFee(1.0, 5);
        assertThat(fee).isEqualTo(50000);
    }

    @Test
    void shouldCalculateFeeForIntegerWeightAndDistanceBetween10And50() {
        double fee = calculator.calculateFee(3, 20);
        assertThat(fee).isEqualTo(170000);
    }

    @Test
    void shouldThrowExceptionWhenWeightIsZero() {
        assertThatThrownBy(() ->
                calculator.calculateFee(0, 10))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
