public class Pokeball {
    public enum Type {
        POKE_BALL(0.2),
        GREAT_BALL(0.4),
        ULTRA_BALL(0.5),
        MASTER_BALL(1.0); // Guaranteed catch

        private final double baseCatchRate;

        Type(double baseCatchRate) {
            this.baseCatchRate = baseCatchRate;
        }

        public double getBaseCatchRate() {
            return baseCatchRate;
        }

        @Override
        public String toString() {
            // Format the enum name as desired, e.g., replace underscores with spaces and capitalize words
            String name = name().toLowerCase().replace('_', ' ');
            String[] words = name.split(" ");
            StringBuilder formattedName = new StringBuilder();
            for (String word : words) {
                formattedName.append(Character.toUpperCase(word.charAt(0)))
                        .append(word.substring(1))
                        .append(" ");
            }
            return formattedName.toString().trim();
        }
    }

    private final Type type;

    public Pokeball(Type type) {
        this.type = type;
    }

    public double getBaseCatchRate() {
        return type.getBaseCatchRate();
    }

    public String getPokeballName() {
        return type.toString();
    }
}
