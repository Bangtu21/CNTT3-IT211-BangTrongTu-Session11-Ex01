Phí vận chuyển không chính xác khi cân nặng là số lẻ (ví dụ: 1.5kg) hoặc khoảng cách nằm ở 
các ngưỡng biên (ví dụ: 49km, 50km) tại vì:
    1. Tính lỗi phí cân nặng số lẻ:
        - Ví dụ 1.5kg thì phí đúng sẽ phải là 60.000 nhưng trong code hiện tại có Math.floor() tức là 
làm tròn xuống cho nên 60.000 nó sẽ làm tròn xuống 50.000
    2. Lỗi tính phí ngưỡng khoảng cách 50km
        - Theo nghiệp vụ thì khoảng cách < 50km tính 5.000/km còn nếu khoảng cách >=50km thì tính 4.000/km nên trong code
            if (distanceKm < 10) {
                distanceFee = 0;
            } else if (distanceKm < 50) {
                distanceFee = distanceKm * 5000;
            } else {
                distanceFee = distanceKm * 4000;
            }
        Khi distanceKm = 49 thì phí sẽ là 49*5000=245000 và khi distanceKm = 50 thì phí sẽ là 50*4000=200000
    ==> Khoảng cách tăng thêm 1km nhưng phí lại giảm 45.000 vậy nên đây là lỗi logic nghiệp vụ