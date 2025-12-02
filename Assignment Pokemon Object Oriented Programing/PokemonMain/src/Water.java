public class Water extends Pokemon{

    public Water(int star,int health, int dmg, String name) {
        super(star,health,dmg, name);
    }

    //================== PUBLIC METHODS ====================//

    public String GetElementName(){
        return "Water";
    }

    public int PokemonEffect(Pokemon otherPokemon){
        if(otherPokemon instanceof Electric){
            return PokemonSys.NORMAL;
        }
        if(otherPokemon instanceof Fire){
            return PokemonSys.EFFECTIVE;
        }
        if(otherPokemon instanceof Water||otherPokemon instanceof Grass){
            return PokemonSys.NOT_EFFECTIVE;
        }
        return 0;
    }
}
