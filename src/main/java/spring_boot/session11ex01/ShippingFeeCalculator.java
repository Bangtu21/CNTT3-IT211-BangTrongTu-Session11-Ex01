package spring_boot.session11ex01;

public class ShippingFeeCalculator {
    public double calculateFee(double weightKg, double distanceKm) {
        if (weightKg <= 0 || distanceKm <= 0) {
            throw new IllegalArgumentException("Khối lượng và khoảng cách không hợp lệ");
        }

        double weightFee;

        if (weightKg <= 1) {
            weightFee = 50000;
        } else {
            long extraKg = (long) Math.ceil(weightKg - 1);
            weightFee = 50000 + extraKg * 10000;
        }

        double distanceFee;
        if (distanceKm < 10) {
            distanceFee = 0;
        } else if (distanceKm < 50) {
            distanceFee = distanceKm * 5000;
        } else {
            // 10 -> 49.999 km tính 5.000/km
            // từ km thứ 50 trở đi tính 4.000/km
            distanceFee = (50 * 5000) + ((distanceKm - 50) * 4000);
        }
        return weightFee + distanceFee;
    }
}
