public class Displayer {

    StorePokemon storePokemon = new StorePokemon();

    public Displayer(){}

    public void PrintMainMenu(){
        System.out.println("===========================================");
        System.out.println("|       Welcome to  Pokémon Ga-Olé!       |");
        System.out.println("|         \"Battle and Catch\" mode         |");
        System.out.println("===========================================");
        System.out.println("Enter PlayerID ");
        System.out.println("[1] Player 1");
        System.out.println("[2] Player 2");
        System.out.println("[3] Player 3");
        System.out.println("[4] Player 4");
        System.out.println("[5] Player 5");
        System.out.println("[6] Exit Game");
    }

    public void PrintMenu(){
        System.out.println("===========================================");
        System.out.println("|           Pokémon Ga-Olé Menu           |");
        System.out.println("===========================================");
        System.out.println("[1] Battle and Catch");
        System.out.println("[2] Display Player's Pokemon");
        System.out.println("[3] Delete Player's Pokemon");
        System.out.println("[4] Display Top Scorer");
        System.out.println("[5] Exit");
    }

    public void PrintStage(){
        System.out.println("===========================================");
        System.out.println("|               Choose Stage              |");
        System.out.println("===========================================");
        System.out.println("[1] Volcano (Fire and Electric type Pokemon in this stage)");
        System.out.println("[2] Forest  (Water and Grass type Pokemon in this stage)");
    }

    public void DisplayPokemonStats(String name){
        int star = storePokemon.GetPokemonStarLevel(name);
        star++;
        System.out.printf("   Element: "+ storePokemon.GetElementName(storePokemon.GetPokemonElement(name))+
                          "\n   Star Level: "+star+"\n\n");
    }

    public void PrintTeam(Player player){
        System.out.println("=========================================================");
        System.out.println("|     Name            Element     Health  Damage  Star  |");
        System.out.println("|-------------------------------------------------------|");
        for(int i = 0; i<player.GetTeam().length;i++){ //loop through player's team
            if(player.GetPokemonAtPos(0)==null){ //check if player have at least 1 pokemon
                System.out.println("|               No pokemon at the moment               |"); //display error when there is no pokemon
                break;
            }else if(player.GetPokemonAtPos(i)!=null){ //print Pokemon's name, health, damage, level and xp if its not null
                System.out.printf("|[%1d] %-17s%-12s%-8d%-9d%-5d|\n",i+1,player.GetPokemonAtPos(i).GetName(),player.GetPokemonAtPos(i).GetElementName(),
                        player.GetPokemonAtPos(i).GetFullHealth(),player.GetPokemonAtPos(i).GetDmg()
                        ,player.GetPokemonAtPos(i).GetStar()+1);
            }else{
                break;
            }
        }
        System.out.println("=========================================================");
    }

    public void PrintBattle(Player player, Pokemon enemyPokemon){
        System.out.println("================================");
        System.out.println("|         ENEMY POKEMON        |");
        System.out.println("|------------------------------|");
        System.out.printf("| %-12s |%15s|\n","("+enemyPokemon.GetName()+")","");
        System.out.printf("| HP  %-8s |%14s |\n",enemyPokemon.GetHealth(),"");
        System.out.printf("| DMG %-8s |%14s |\n",enemyPokemon.GetDmg(),"");
        System.out.println("|------------------------------|");
        System.out.printf("| %-13s| %-13s |\n","","("+player.GetCurPokemon().GetName()+")"); // Display the status of current player's current pokemon
        System.out.printf("| %-13s| HP  %-9s |\n","",player.GetCurPokemon().GetHealth());
        System.out.printf("| %-13s| DMG %-9s |\n","",player.GetCurPokemon().GetDmg());
        System.out.println("|------------------------------|");
        System.out.printf ("| PLAYER %1d        SCORE %-6d |\n",(player.GetId()+1),player.GetScore());
        System.out.println("|------------------------------|");
        System.out.println("|[1] Battle                    |");
        System.out.println("|[2] Change Pokemon            |");
        System.out.println("================================");
    }

    public void DisplayCurrentTeam(Pokemon p1, Pokemon p2){
        System.out.println("================================");
        System.out.println("|         CHANGE POKEMON       |");
        System.out.println("|------------------------------|");
        System.out.printf("|[1]%-12s                |\n",p1.GetName());
        System.out.printf("|[2]%-12s                |\n",p2.GetName());
        System.out.println("================================");

    }

    public void PrintPokeball(){
        System.out.println("================================");
        System.out.println("|            POKEBALL          |");
        System.out.println("|------------------------------|");
        System.out.println("| Pokeball            Chance   |");
        System.out.println("|------------------------------|");
        System.out.println("| Normal               20%     |");
        System.out.println("| GreatBall            40%     |");
        System.out.println("| UltraBall            60%     |");
        System.out.println("| MasterBall           100%    |");
        System.out.println("================================");
        System.out.println("| 1 Star               -10%    |");
        System.out.println("| 2 Star               -20%    |");
        System.out.println("| 3 Star               -30%    |");
        System.out.println("| 4 Star               -40%    |");
        System.out.println("================================");
        System.out.println("You will get a random Pokeball.");
        System.out.println("Decrease chance base on enemy Pokemon star level");
        System.out.println("Each space press in 5 second may increase the chance by 5 percent ");
        System.out.println("Press enter to start");
    }
}

