public class Grass extends Pokemon{

    public Grass(int star,int health, int dmg, String name) {
        super(star,health,dmg, name);
    }

    //================== PUBLIC METHODS ====================//

    public String GetElementName(){
        return "Grass";
    }

    public int PokemonEffect(Pokemon otherPokemon) {
        if(otherPokemon instanceof Electric){
            return PokemonSys.NORMAL;
        }
        if(otherPokemon instanceof Water){
            return PokemonSys.EFFECTIVE;
        }
        if(otherPokemon instanceof Fire||otherPokemon instanceof Grass){
            return PokemonSys.NOT_EFFECTIVE;
        }
        return 0;
    }
}
