import java.io.IOException;
import java.util.Scanner;

public class PokemonMain {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        PokemonSys ps = new PokemonSys();
        Displayer displayer = new Displayer();

        int option = 0, playerId, playerOption, stage;
        int pokemonOpt;
        String p1, p2, p3;

        do {
            try {
                displayer.PrintMainMenu();
                option = input.nextInt();
                if (option >= 1 && option <= 5) {
                    System.out.println("Success! PlayerID found");
                    playerId = option - 1;
                    if (ps.GetPlayer(playerId).GetTeam()[0] == null) {
                        System.out.println("Seems like you don't have a Pokemon in your team, so choose one random Pokemon");
                        p1 = ps.StarterPokemon(null, null);
                        p2 = ps.StarterPokemon(p1, null);
                        p3 = ps.StarterPokemon(p1, p2);
                        while (true) {
                            System.out.println("[1]" + p1);
                            displayer.DisplayPokemonStats(p1);
                            System.out.println("[2]" + p2);
                            displayer.DisplayPokemonStats(p2);
                            System.out.println("[3]" + p3);
                            displayer.DisplayPokemonStats(p3);
                            System.out.println("Select which Pokemon you want to start with.");
                            pokemonOpt = input.nextInt();
                            if (pokemonOpt < 1 || pokemonOpt > 3) {
                                System.out.println("Invalid option");
                            } else {
                                switch (pokemonOpt) {
                                    case 1:
                                        ps.AddPokemon(playerId, p1);
                                        break;
                                    case 2:
                                        ps.AddPokemon(playerId, p2);
                                        break;
                                    case 3:
                                        ps.AddPokemon(playerId, p3);
                                        break;
                                }
                                break;
                            }
                        }
                    }
                    do {
                        Player player = ps.GetPlayer(playerId);
                        ps.RefillPokemon(playerId);
                        displayer.PrintMenu();
                        playerOption = input.nextInt();

                        if (playerOption == 1) { // Battle
                            displayer.PrintStage();
                            while (true) {
                                stage = input.nextInt() - 1;
                                if (stage == 0 || stage == 1) {
                                    System.out.println("You chose Stage " + (stage + 1));
                                    break;
                                } else {
                                    System.out.println("Invalid Stage!");
                                }
                            }

                            Pokemon enemyPokemon = null;
                            while (enemyPokemon == null) {
                                try {
                                    enemyPokemon = ps.GetEnemyPokemon(stage);
                                    if (enemyPokemon == null) {
                                        System.out.println("No enemy Pokemon found, retrying...");
                                    }
                                } catch (Exception e) {
                                    System.out.println("An error occurred: " + e.getMessage());
                                    break;
                                }
                            }

                            if (enemyPokemon != null) {
                                try {
                                    System.out.println("A wild " + enemyPokemon.GetName() + " has appeared!");
                                } catch (NullPointerException e) {
                                    System.out.println("Error! Failed to retrieve enemy Pokemon name.");
                                }
                            }

                            displayer.PrintTeam(player);
                            System.out.println("Choose which 2 Pokemon you want in your team for this battle");
                            int battle1, battle2;
                            Pokemon battlePokemon1, battlePokemon2;
                            while (true) {
                                System.out.println("Choose your first Pokemon! (Will be your current Pokemon, can change to second Pokemon during battle)");
                                battle1 = input.nextInt();
                                if (battle1 >= 1 && battle1 <= player.GetTeam().length && player.GetPokemonAtPos(battle1 - 1) != null) {
                                    battlePokemon1 = player.GetPokemonAtPos(battle1 - 1);
                                    player.SetCurPokemon(battlePokemon1);
                                    break;
                                } else {
                                    System.out.println("Invalid option. Please enter a valid Pokemon ID.");
                                }
                            }
                            while (true) {
                                System.out.println("Choose your second Pokemon! (If you don't have a second Pokemon enter 0 for a random rental Pokemon)");
                                battle2 = input.nextInt();
                                if (battle2 == 0) {
                                    battlePokemon2 = ps.RentalPokemon();
                                    break;
                                }
                                if (battle2 == battle1) {
                                    System.out.println("Cannot choose the same Pokemon!!");
                                } else if (battle2 >= 1 && battle2 <= player.GetTeam().length && player.GetPokemonAtPos(battle2 - 1) != null) {
                                    battlePokemon2 = player.GetPokemonAtPos(battle2 - 1);
                                    break;
                                } else {
                                    System.out.println("Invalid option. Please enter a valid Pokemon ID.");
                                }
                            }
                            player.SetBattlePokemon(battlePokemon1, battlePokemon2);
                            System.out.println("There will be a pop out window which you may need to switch to the window manually\n");
                            input.nextLine();
                            while (true) {
                                int battleOption;
                                displayer.PrintBattle(player, enemyPokemon);
                                battleOption = input.nextInt();
                                if (battleOption == 1) {
                                    ps.BattlePokemon(player.GetCurPokemon(), enemyPokemon, player);
                                } else if (battleOption == 2) {
                                    while (true) {
                                        displayer.DisplayCurrentTeam(battlePokemon1, battlePokemon2);
                                        System.out.println("Select which Pokemon you want to switch to. 1 or 2");
                                        battleOption = input.nextInt();
                                        if (battleOption == 1 && !player.GetBattlePokemon()[0].GetIsFaint()) {
                                            player.SetCurPokemon(battlePokemon1);
                                            break;
                                        } else if (battleOption == 2 && !player.GetBattlePokemon()[1].GetIsFaint()) {
                                            player.SetCurPokemon(battlePokemon2);
                                            break;
                                        } else {
                                            System.out.println("Invalid Pokemon ID or Pokemon has fainted");
                                        }
                                    }
                                }
                                if (player.GetCurPokemon().GetIsFaint() && !player.AllBattlePokemonFainted()) {
                                    System.out.println(player.GetCurPokemon().GetName() + " has fainted. Change to another Pokemon.");
                                    // Automatically switch to the other Pokemon
                                    if (player.GetBattlePokemon()[0].GetIsFaint()) {
                                        player.SetCurPokemon(battlePokemon2);
                                    } else {
                                        player.SetCurPokemon(battlePokemon1);
                                    }
                                }

                                if (enemyPokemon.GetIsFaint()) {
                                    System.out.println("You win! Now you have a chance to catch " + enemyPokemon.GetName());
                                    displayer.PrintPokeball();
                                    input.nextLine();
                                    input.nextLine();
                                    ps.CatchPokemon(player, enemyPokemon);
                                    break;
                                } else if (player.AllBattlePokemonFainted()) {
                                    System.out.println("You lost!");
                                    break;
                                }
                            }

                        } else if (playerOption == 2) {
                            displayer.PrintTeam(player);
                        } else if (playerOption == 3) {
                            displayer.PrintTeam(player);
                            do {
                                System.out.println("Enter the Pokemon ID to delete the Pokemon");
                                System.out.println("Enter 0 to go back");
                                playerOption = input.nextInt();
                                if (playerOption == 0) {
                                    break;
                                }
                                if (playerOption >= 1 && playerOption <= 5) {
                                    try {
                                        Pokemon[] team = player.GetTeam();
                                        int nonNullPokemonCount = 0;

                                        for (Pokemon pokemon : team) {
                                            if (pokemon != null) {
                                                nonNullPokemonCount++;
                                            }
                                        }
                                        if (team[playerOption - 1] != null) {
                                            if (nonNullPokemonCount > 1) {
                                                ps.DeletePokemon(playerId, playerOption - 1);
                                                break; // Exit the loop after successful deletion
                                            } else {
                                                System.out.println("You cannot delete the last Pokemon in your team.");
                                            }
                                        } else {
                                            System.out.println("No Pokemon at this slot.");
                                        }
                                    } catch (Exception e) {
                                        System.out.println("An error occurred: " + e.getMessage());
                                    }
                                } else {
                                    System.out.println("No Pokemon at this slot.\n");
                                }
                            } while (true);
                        } else if (playerOption == 4) {
                            ps.DisplayTopScorers();
                        } else if (playerOption <= 0 || playerOption > 6) {
                            System.out.println("Invalid Option!!!");
                        }
                    } while (playerOption != 5);
                } else if (option <= 0 || option > 6) {
                    System.out.println("Invalid PlayerID! Try again");
                }
            } catch (Exception e) {
                System.out.println("An error occurred: " + e.getMessage());
                input.nextLine(); // Clear the scanner buffer
            }
        } while (option != 6);
        System.out.println("Thank you for playing");
    }
}
