public class Electric extends Pokemon{

    public Electric(int star,int health, int dmg, String name) {
        super(star,health,dmg, name);
    }

    //================== PUBLIC METHODS ====================//

    public String GetElementName(){
        return "Electric";
    }

    public int PokemonEffect(Pokemon pokemon) {
        if(pokemon instanceof Fire){
            return PokemonSys.NORMAL;
        }
        if(pokemon instanceof Water){
            return PokemonSys.EFFECTIVE;
        }
        if(pokemon instanceof Electric||pokemon instanceof Grass){
            return PokemonSys.NOT_EFFECTIVE;
        }
        return 0;
    }
}
