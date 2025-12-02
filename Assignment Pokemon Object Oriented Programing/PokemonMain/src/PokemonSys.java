import java.util.Random;
import java.util.Arrays;
import java.util.Comparator;

public class PokemonSys {

    private final Player[] allPlayer ;
    private final Stage[] stages;

    Random random = new Random();
    StorePokemon storePokemon = new StorePokemon();

    public final static int EFFECTIVE        =  2;
    public final static int NORMAL           =  3;
    public final static int NOT_EFFECTIVE    =  4;

    public final static int HEALTH           = 1;
    public final static int DAMAGE           = 2;
    public final static int ELEMENT          = 3;

    public final static int FIRE             = 0;
    public final static int WATER            = 1;
    public final static int GRASS            = 2;
    public final static int ELECTRIC         = 3;

    //=============================== CONSTRUCTOR ===================================

    public PokemonSys(){
        allPlayer = new Player[5];
        for (int i = 0; i < 5; i++) {
            allPlayer[i] = new Player(i);
        }
        stages = new Stage[2];
        stages[0] = new Stage(FIRE,ELECTRIC);
        stages[1] = new Stage(WATER,GRASS);
    }

    //============================ PRIVATE METHOD ================================

    private int Randomizer(int aspect, int star){
        int range,min,max;
        double multiplier;
        if(aspect == HEALTH){
            switch (star){
                case 0:
                    multiplier = 1; break;
                case 1:
                    multiplier = 1.2; break;
                case 2:
                    multiplier = 1.3; break;
                case 3:
                    multiplier = 1.4; break;
                default:
                    return 0;
            }
            min = 25; //minimum of 25 health
            max = 50; //maximum of 50 health
            range = (int)((max * multiplier) - (min * multiplier) + 1);
            return random.nextInt(range) + (int) (min * multiplier);
        }
        else if(aspect == DAMAGE){
            switch (star){
                case 0:
                    multiplier = 1; break;
                case 1:
                    multiplier = 1.1; break;
                case 2:
                    multiplier = 1.2; break;
                case 3:
                    multiplier = 1.3; break;
                default:
                    return 0;
            }
            min = 10;
            max = 25;
            range = (int)((max * multiplier) - (min * multiplier) + 1);
            return random.nextInt(range) + (int) (min * multiplier);
        }else if(aspect == ELEMENT){
            min = 1; //minimum of 2 damage
            max = 4; //maximum of 5 damage
            range = (int)(max - min + 1);
            return random.nextInt(range);
        }
        return 0;
    }

    private boolean IsTeamFull(int playerId){
        for(int i = 0;i < allPlayer[playerId].GetTeam().length;i++){
            if(allPlayer[playerId].GetPokemonAtPos(i)==null){
                return false;
            }
        }
        return true;
    }


    //for battle
    private double ElementMultiplier(Pokemon p1, Pokemon p2) {
        switch (p1.PokemonEffect(p2)) {
            case PokemonSys.NOT_EFFECTIVE:
                return 0.6;
            case PokemonSys.EFFECTIVE:
                return 1.4;
            case PokemonSys.NORMAL:
                return 1;
            default:
                return 1.0;
        }
    }

    private double GetCatchChanceDecrease(int star) {
        switch (star) {
            case 0:
                return 0.0;
            case 1:
                return 0.1;
            case 2:
                return 0.2;
            case 3:
                return 0.3;
            case 4:
                return 0.4;
            default:
                return 0.0;
        }
    }

    private Pokeball GetRandomPokeball() {
        int roll = random.nextInt(100); // Roll a number between 0 and 99
        if (roll < 60) {
            return new Pokeball(Pokeball.Type.POKE_BALL); // 60% chance
        } else if (roll < 85) {
            return new Pokeball(Pokeball.Type.GREAT_BALL); // 25% chance
        } else if (roll < 95) {
            return new Pokeball(Pokeball.Type.ULTRA_BALL); // 10% chance
        } else {
            return new Pokeball(Pokeball.Type.MASTER_BALL); // 5% chance
        }
    }

    //=============================== PUBLIC METHOD ===================================

    //storePokemon.GetPokemon((Randomizer(ELEMENT)),RandomStarLevel())
    public String StarterPokemon(String p1, String p2){
        int randValue = random.nextInt(100);  // Generate a random number between 0 and 99
        int star;
        if (randValue < 50) {
            star = 0;  // 50% chance for 1-star
        } else if (randValue < 80) {
            star = 1;  // 30% chance for 2-star
        } else if (randValue < 95) {
            star = 2;  // 15% chance for 3-star
        } else {
            star = 3;  // 5% chance for 4-star
        }
        while(true){
            //Randomizer only return a random element
            String pokemon = storePokemon.GetPokemon((Randomizer(ELEMENT,star)),star);
            boolean p1Equals = (p1 != null && p1.equals(pokemon));
            boolean p2Equals = (p2 != null && p2.equals(pokemon));

            if (!p1Equals && !p2Equals) {
                return pokemon;
            }
        }
    }

    public Pokemon RentalPokemon(){
        int randValue = random.nextInt(100);  // Generate a random number between 0 and 99
        int star;
        if (randValue < 50) {
            star = 0;
        } else if (randValue < 80) {
            star = 1;
        } else{
            star = 2;
        }
        String name = storePokemon.GetPokemon((Randomizer(ELEMENT,star)),star);
        int element = storePokemon.GetPokemonElement(name);
        int health = Randomizer(HEALTH,star);
        int damage = Randomizer(DAMAGE,star);
        Pokemon newPokemon;
        switch (element) {
            case FIRE: newPokemon = new Fire(star, health, damage, name);
                System.out.println("Added "+name+" Pokémon as your rental ");
                return newPokemon;
            case WATER: newPokemon = new Water(star, health, damage, name);
                System.out.println("Added "+name+" Pokémon as your rental ");
                return newPokemon;
            case GRASS: newPokemon = new Grass(star, health, damage, name);
                System.out.println("Added "+name+" Pokémon as your rental ");
                return newPokemon;
            case ELECTRIC: newPokemon = new Electric(star, health, damage, name);
                System.out.println("Added "+name+" Pokémon as your rental ");
                return newPokemon;
        }
        return null;
    }

    public void AddPokemon(int playerId, String name){
        int star = storePokemon.GetPokemonStarLevel(name);
        int element = storePokemon.GetPokemonElement(name);
        if(IsTeamFull(playerId)) {
            System.out.println("Team is full for player " + playerId+1);
            return ;
        }
        for(int i = 0; i < allPlayer[playerId].GetTeam().length;i++){ //find empty space in the array to add Pokemon
            if(allPlayer[playerId].GetPokemonAtPos(i)==null){//Randomized health,level,damage and type when adding pokemon
                int health = Randomizer(HEALTH,star);
                int damage = Randomizer(DAMAGE,star);
                Pokemon newPokemon;
                switch (element) {
                    case FIRE: newPokemon = new Fire(star, health, damage, name);
                        allPlayer[playerId].SetTeam(newPokemon,i);
                        System.out.println("Added "+name+" Pokémon to player ID: " + playerId + 1);
                        return;
                    case WATER: newPokemon = new Water(star, health, damage, name);
                        allPlayer[playerId].SetTeam(newPokemon,i);
                        System.out.println("Added "+name+" Pokémon to player ID: " + playerId + 1);
                        return;
                    case GRASS: newPokemon = new Grass(star, health, damage, name);
                        allPlayer[playerId].SetTeam(newPokemon,i);
                        System.out.println("Added "+name+" Pokémon to player ID: " + playerId + 1);
                        return;
                    case ELECTRIC: newPokemon = new Electric(star, health, damage, name);
                        allPlayer[playerId].SetTeam(newPokemon,i);
                        System.out.println("Added "+name+" Pokémon to player ID: " + playerId + 1);
                        return;
                }
            }
        }
    }

    public void DeletePokemon(int playerId, int pokemonId) {
        Player player = allPlayer[playerId];
        if (pokemonId >= 0 && pokemonId < player.GetTeam().length) {
            Pokemon pokemon = player.GetPokemonAtPos(pokemonId);
            if (pokemon != null) {
                String name = pokemon.GetName();
                player.GetTeam()[pokemonId] = null;
                System.out.println("Successfully deleted " + name);
                // Shift the Pokémon array to the left
                for (int i = pokemonId; i < player.GetTeam().length - 1; i++) {
                    player.GetTeam()[i] = player.GetTeam()[i + 1];
                }
                player.GetTeam()[player.GetTeam().length - 1] = null;
            } else {
                System.out.println("No Pokemon at this slot.");
            }
        } else {
            System.out.println("Invalid Pokemon ID.");
        }
    }

//==================CATCH METHOD ====================//

    public void CatchPokemon(Player player, Pokemon enemyPokemon) {
        // Retrieve a random Pokéball
        Pokeball pokeball = GetRandomPokeball();
        int id = player.GetId()+1;
        System.out.println("You got "+pokeball.getPokeballName());
        // Use the SmashButton class to get the number of button presses
        SmashButton smashButton = new SmashButton();
        smashButton.SetDuration(5000); // Set duration to 5 seconds
        int buttonPresses = smashButton.countSpacebarPresses();

        // Calculate the catch chance
        double baseCatchRate = pokeball.getBaseCatchRate();
        double additionalChance = buttonPresses * 0.05; // 0.05 chance per button press
        double starDecrease = GetCatchChanceDecrease(enemyPokemon.GetStar()+1);
        double totalCatchChance = baseCatchRate + additionalChance - starDecrease;

        // Ensure the total catch chance is within the valid range [0.0, 1.0]
        totalCatchChance = Math.min(Math.max(totalCatchChance, 0.0), 1.0);

        // Determine if the Pokémon is caught
        double randomChance = random.nextDouble(); // Random number between 0.0 and 1.0
        boolean isCaught = randomChance < totalCatchChance;

        if (isCaught) {
            enemyPokemon.SetCaught(true); // Mark the Pokémon as caught

            // Find the next available slot in the player's team
            for (int i = 0; i < player.GetTeam().length; i++) {
                if (player.GetTeam()[i] == null) {
                    player.SetTeam(enemyPokemon, i); // Add Pokémon to the team
                    break;
                }
            }
            System.out.println("Player " + id + " caught " + enemyPokemon.GetName() + "!");
            player.CatchPokemonScore(enemyPokemon);
        } else {
            System.out.println("Player " + id + " failed to catch " + enemyPokemon.GetName() + ".");
        }
    }

    //==================BATTLE METHOD ====================//

    public void BattlePokemon( Pokemon playerPokemon, Pokemon enemyPokemon, Player player){
        double multiplier = 0;
        int dmg;
        int min = 15;
        int max = 45;
        int playerCount = 0;
        int enemyCount = random.nextInt(max - min + 1) + min;
        System.out.println("Amount of count to do damage to the Pokemon: "+enemyCount);
        SmashButton sm = new SmashButton();
        sm.SetDuration(6000);
        playerCount = sm.countSpacebarPresses();
        System.out.println("You have press space "+playerCount+" time");
        if(enemyCount > playerCount){
            System.out.println("Enemy Pokemon have more count than you by "+(enemyCount - playerCount));
            multiplier = ElementMultiplier(enemyPokemon, playerPokemon);//swap for now
            dmg = (int)(enemyPokemon.GetDmg() * multiplier);
            playerPokemon.SetHealth(playerPokemon.GetHealth()-dmg);
            System.out.println("Enemy Pokemon deal "+dmg);
            if(playerPokemon.GetHealth()<=0){
                playerPokemon.SetHealth(0);
                playerPokemon.SetIsFaint(true);
            }
        }if(playerCount > enemyCount){
            System.out.println("Player Pokemon have more count than enemy Pokemon by "+(playerCount - enemyCount));
            multiplier = ElementMultiplier(playerPokemon, enemyPokemon);//swap for now
            dmg = (int)(playerPokemon.GetDmg() * multiplier);
            enemyPokemon.SetHealth(enemyPokemon.GetHealth()-dmg);
            System.out.println("Player Pokemon deal "+dmg);
            if(enemyPokemon.GetHealth()<=0){
                enemyPokemon.SetHealth(0);
                enemyPokemon.SetIsFaint(true);
                player.BattlePokemonScore(enemyPokemon);
            }
        }
    }

    public Pokemon GetEnemyPokemon(int stage) {
        int element = stages[stage].GetRandomElement();
        int star = stages[stage].GetRandomStar();
        int health = Randomizer(HEALTH, star);
        int damage = Randomizer(DAMAGE, star);
        String name = storePokemon.GetPokemon(element, star);
        return switch (element) {
            case FIRE -> new Fire(star, health, damage, name);
            case WATER -> new Water(star, health, damage, name);
            case GRASS -> new Grass(star, health, damage, name);
            case ELECTRIC -> new Electric(star, health, damage, name);
            default -> throw new IllegalArgumentException("Invalid element type: " + element);
        };
    }
    //====================================================================
    public void RefillPokemon(int playerId){
        for(int i = 0; i < allPlayer[playerId].GetTeam().length;i++){
            if(allPlayer[playerId].GetTeam()[i]!=null){
                allPlayer[playerId].GetTeam()[i].SetHealth(allPlayer[playerId].GetTeam()[i].GetFullHealth());
                allPlayer[playerId].GetTeam()[i].SetIsFaint(false);
            }
        }
    }


    public void DisplayTopScorers() {
        // Create a copy of the allPlayer array to avoid modifying the original array
        Player[] playersCopy = Arrays.copyOf(allPlayer, allPlayer.length);

        // Sort the copy of the player array based on scores in descending order
        Arrays.sort(playersCopy, new Comparator<Player>() {
            @Override
            public int compare(Player p1, Player p2) {
                return Integer.compare(p2.GetScore(), p1.GetScore());
            }
        });

        // Display the top 3 scorers
        System.out.println("Top 3 Scorers:");
        for (int i = 0; i < Math.min(3, playersCopy.length); i++) {
            Player player = playersCopy[i];
            System.out.println("Player ID: " + (player.GetPlayerId()+1) + " - Score: " + player.GetScore());
        }
    }

    public Player GetPlayer(int id){
        return this.allPlayer[id];
    }
}
