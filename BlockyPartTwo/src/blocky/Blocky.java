package blocky;

/*
Author: Veronica Schmidt
Reviewed: December 5, 2026

This script was part of the Programming with Java II course at The College of St. Scholastica;
    as such, some portions were created with the help of my professor, Kris Glesener, and his TAs
*/

public class Blocky
{
    public static void main(String[] args)
    {
        Game game = new Game();
        GameRenderer gameRenderer = new GameRenderer(game);
        gameRenderer.display();
    }
}
