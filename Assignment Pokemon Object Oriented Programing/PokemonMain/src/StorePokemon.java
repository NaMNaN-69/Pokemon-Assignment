public class StorePokemon{
    private final String[][] allPokemonName;                        // all pokemon in the game
    public StorePokemon() {
        //first[] is the element of the Pokemon
        //second[] is the star level of the Pokemon
        //each indicate a specific pokemon
        allPokemonName = new String[4][4]; // Initialize the array with dimensions 6x2

        allPokemonName[0][0] = "Charmander";//fire[0]
        allPokemonName[0][1] = "Vulpix";
        allPokemonName[0][2] = "Arcanine";
        allPokemonName[0][3] = "Moltres";

        allPokemonName[1][0] = "Squirtle";//water[1]
        allPokemonName[1][1] = "Seadra";
        allPokemonName[1][2] = "Gyarados";
        allPokemonName[1][3] = "Kyogre";

        allPokemonName[2][0] = "Bulbasaur";//grass[2]
        allPokemonName[2][1] = "Chikorita";
        allPokemonName[2][2] = "Exeggutor";
        allPokemonName[2][3] = "Celebi";

        allPokemonName[3][0] = "Pikachu";// electric[3]
        allPokemonName[3][1] = "Magnemite";
        allPokemonName[3][2] = "Electivire";
        allPokemonName[3][3] = "Thundurus";
    }
    //================== PUBLIC METHODS ====================//

    public String GetPokemon(int element, int star){
        return allPokemonName[element][star];
    }

    public String[][] GetPokemonList(){
        return this.allPokemonName;
    }

    public String GetElementName(int e){
        if(e==0){
            return "Fire";
        }
        else if(e==1){
            return "Water";
        }
        else if(e==2){
            return "Grass";
        }
        else if(e==3){
            return "Electric";
        }
        else{
            return "";
        }
    }
    public int GetPokemonElement(String name){
        for (int i = 0; i < GetPokemonList().length; i++) {
            for (int j = 0; j < GetPokemonList()[i].length; j++) {
                if (GetPokemonList()[i][j].equals(name)) {
                    return i;
                }
            }
        }
        return 0;
    }

    public int GetPokemonStarLevel(String name){
        for (int i = 0; i < GetPokemonList().length; i++) {
            for (int j = 0; j < GetPokemonList()[i].length; j++) {
                if (GetPokemonList()[i][j].equals(name)) {
                    return j;
                }
            }
        }
        return 0;
    }
}