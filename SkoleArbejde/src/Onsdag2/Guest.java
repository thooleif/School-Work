package Onsdag2;

    public class Guest {
        private String name;
        private int pbCount;
        private int bfCount;

        Guest(String name, int pbCount, int bfCount){
            this.name = name;
            this.pbCount = pbCount;
            this.bfCount = bfCount;
        }

        public String getName() {
            return name;
        }

        public int getBfCount() {
            return bfCount;
        }

        public int getPbCount() {
            return pbCount;
        }

        public void setPbCount(int pbCount) {
            this.pbCount = pbCount;
        }

        public void setBfCount(int bfCount){
            this.bfCount = bfCount;
        }

        @Override
        public String toString() {
            return "Guest: " + name + " - Rentals: " + "Paddleboard: " + pbCount + " - Breakfast: " + bfCount;
        }
    }
