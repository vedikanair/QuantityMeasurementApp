package com.apps.quantitymeasurement;

public class QuantityMeasurementApp {

    public static class Inches {
        private final double value;

        public Inches(double value) {
            this.value = value;
        }

        @Override
        public boolean equals(Object obj) {

            // Same reference
            if (this == obj) return true;

            // Null + type check
            if (obj == null || getClass() != obj.getClass()) return false;

            // Cast
            Inches other = (Inches) obj;

            // Safe comparison
            return Double.compare(this.value, other.value) == 0;
        }
    }

    public static class Feet {
        private final double value;

        public Feet(double value) {
            this.value = value;
        }

        @Override
        public boolean equals(Object obj) {

            // 1. Same reference
            if (this == obj) return true;

            // 2. Null + type check
            if (obj == null || getClass() != obj.getClass()) return false;

            // 3. Cast
            Feet other = (Feet) obj;

            // 4. Safe comparison
            return Double.compare(this.value, other.value) == 0;
        }
    }
}