package org.example;

public class DomainModel {

    public enum FishState {
        IN_BOTTLE,
        IN_TRANSIT,
        IN_EAR,
        DEAD
    }

    public enum ArthurMentalState {
        CONFIDENT,
        BLINKING_AND_CONFUSED,
        PANIC
    }

    public static class Item {
        private final String name;
        private final int familiarityIndex;

        public Item(String name, int familiarityIndex) {
            this.name = name;
            this.familiarityIndex = familiarityIndex;
        }

        public String getName() { return name; }
        public int getFamiliarityIndex() { return familiarityIndex; }
    }

    public static class BabelFish {
        private FishState state = FishState.IN_BOTTLE;
        private int secondsInAir = 0;

        public FishState getState() { return state; }

        public void extractFromBottle() {
            if (state == FishState.IN_BOTTLE) {
                state = FishState.IN_TRANSIT;
                secondsInAir = 0;
            }
        }

        public void passTime(int seconds) {
            if (state == FishState.IN_TRANSIT) {
                secondsInAir += seconds;
                if (secondsInAir > 5) {
                    state = FishState.DEAD;
                }
            }
        }

        public void putInEar() {
            if (state == FishState.IN_TRANSIT) {
                state = FishState.IN_EAR;
            } else if (state == FishState.DEAD) {
                throw new IllegalStateException("Нельзя засунуть мертвую рыбку в ухо!");
            }
        }
    }

    public static class Human {
        private final String name;
        private int stressLevel;
        private boolean hasFishInEar = false;

        public Human(String name, int initialStress) {
            this.name = name;
            setStressLevel(initialStress);
        }

        public String getName() { 
            return name; 
        }

        public void setStressLevel(int stress) {
            this.stressLevel = Math.max(0, Math.min(100, stress));
        }

        public int getStressLevel() { return stressLevel; }
        public boolean hasFish() { return hasFishInEar; }

        public ArthurMentalState getMentalState() {
            if (stressLevel <= 30) return ArthurMentalState.CONFIDENT;
            if (stressLevel <= 70) return ArthurMentalState.BLINKING_AND_CONFUSED;
            return ArthurMentalState.PANIC;
        }

        public void observeItem(Item item) {
            int stressChange = -(item.getFamiliarityIndex() * 10);
            setStressLevel(this.stressLevel + stressChange);
        }

        public void acceptFish(BabelFish fish) {
            if (fish.getState() == FishState.IN_TRANSIT) {
                fish.putInEar();
                this.hasFishInEar = true;
                setStressLevel(this.stressLevel + 15);
            } else {
                throw new IllegalArgumentException("Рыбка не готова к пересадке!");
            }
        }
    }
}