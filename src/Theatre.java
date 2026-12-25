public class Theatre {
    public static void main(String[] args) {

        Actor actor1 = new Actor("Иван", "Петров", Gender.MALE, 180);
        Actor actor2 = new Actor("Анна", "Сидорова", Gender.FEMALE, 165);
        Actor actor3 = new Actor("Сергей", "Иванов", Gender.MALE, 175);

        Director director1 = new Director("Михаил", "Козлов", Gender.MALE, 12);
        Director director2 = new Director("Елена", "Волкова", Gender.FEMALE, 7);

        String musicAuthor = "Пётр Чайковский";
        String choreographer = "Мариус Петипа";


        Show show = new Show("Ревизор", 150, director1);
        Opera opera = new Opera("Евгений Онегин", 180, director2, musicAuthor,
                "Сюжет оперы основан на романе А. С. Пушкина в стихах.", 45
        );
        Ballet ballet = new Ballet("Лебединое озеро", 140, director1, musicAuthor,
                "Романтическая история о принцессе-лебеде.", choreographer
        );

        System.out.println("РАСПРЕДЕЛЕНИЕ АКТЁРОВ");
        show.addActor(actor1);
        show.addActor(actor2);
        show.addActor(actor3);

        opera.addActor(actor2);
        opera.addActor(actor3);

        ballet.addActor(actor1);
        ballet.addActor(actor2);

        System.out.println("СПИСКИ АКТЁРОВ");
        show.printActors();
        opera.printActors();
        ballet.printActors();

        System.out.println("ЗАМЕНА АКТЁРА");
        show.replaceActor(actor2, "Петров");
        show.printActors();

        System.out.println("ЗАМЕНА НЕСУЩЕСТВУЮЩЕГО АКТЁРА");
        ballet.replaceActor(actor3, "Неизвестный");

        System.out.println("ЛИБРЕТТО");
        opera.printLibretto();
        System.out.println();
        ballet.printLibretto();
    }
}