public class Fire extends Pokemon{

    public Fire(int star,int health, int dmg, String name) {
        super(star,health,dmg, name);
    }

    //================== PUBLIC METHODS ====================//

    public String GetElementName(){
        return "Fire";
    }

    public int PokemonEffect(Pokemon otherPokemon) {
        if (otherPokemon instanceof Electric) {
            return PokemonSys.NORMAL;
        }
        if (otherPokemon instanceof Grass) {
            return PokemonSys.EFFECTIVE;
        }
        if (otherPokemon instanceof Fire || otherPokemon instanceof Water) {
            return PokemonSys.NOT_EFFECTIVE;
        }
        return 0;  // Ensure this is an appropriate default value
    }
    }

