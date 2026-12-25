public class Theatre {
    public static void main(String[] args) {
        Actor actor1 = new Actor("Иван", "Петров", Gender.MALE, 180);
        Actor actor2 = new Actor("Анна", "Сидорова", Gender.FEMALE, 165);
        Actor actor3 = new Actor("Сергей", "Иванов", Gender.MALE, 175);

        Director director1 = new Director("Михаил", "Козлов", Gender.MALE, 12);
        Director director2 = new Director("Елена", "Волкова", Gender.FEMALE, 7);

        String musicAuthor = "Пётр Чайковский";
        String choreographer = "Мариус Петипа";

        Show regularShow = new Show("Ревизор", 150, director1);
        Opera opera = new Opera(
                "Евгений Онегин", 180, director2, musicAuthor,
                "Сюжет оперы основан на романе А. С. Пушкина в стихах.", 45
        );
        Ballet ballet = new Ballet(
                "Лебединое озеро", 140, director1, musicAuthor,
                "Романтическая история о принцессе-лебеде.", choreographer
        );

        // Используем дополнительную информацию о спектаклях и людях
        System.out.println("ДОПОЛНИТЕЛЬНАЯ ИНФОРМАЦИЯ О СПЕКТАКЛЯХ");
        System.out.println("«" + regularShow.getTitle() + "», длительность: " + regularShow.getDuration() + " мин.");
        System.out.println("«" + opera.getTitle() + "», длительность: " + opera.getDuration() + " мин., автор музыки: "
                + opera.getMusicAuthor() + ", размер хора: " + opera.getChoirSize() + " чел.");
        System.out.println("«" + ballet.getTitle() + "», длительность: " + ballet.getDuration() + " мин., автор музыки: "
                + ballet.getMusicAuthor() + ", хореограф: " + ballet.getChoreographer());

        System.out.println("Режиссёр " + director1 + " поставил " + director1.getNumberOfShows() + " спектаклей.");
        System.out.println("Режиссёр " + director2 + " поставила " + director2.getNumberOfShows() + " спектаклей.");

        // Пол тоже задействуем
        System.out.println("Пол первого актёра: " + actor1.getGender());
        System.out.println("Пол режиссёра второго спектакля: " + director2.getGender());

        System.out.println("ИНФОРМАЦИЯ ПРО РЕЖИССЁРОВ");
        regularShow.printDirectorInfo();
        opera.printDirectorInfo();
        ballet.printDirectorInfo();

        System.out.println("РАСПРЕДЕЛЕНИЕ АКТЁРОВ");
        regularShow.addActor(actor1);
        regularShow.addActor(actor2);
        regularShow.addActor(actor3);

        opera.addActor(actor2);
        opera.addActor(actor3);

        ballet.addActor(actor1);
        ballet.addActor(actor2);

        System.out.println("СПИСКИ АКТЁРОВ");
        regularShow.printActors();
        opera.printActors();
        ballet.printActors();

        System.out.println("ЗАМЕНА АКТЁРА");
        regularShow.replaceActor(actor2, "Петров");
        regularShow.printActors();

        System.out.println("ЗАМЕНА НЕСУЩЕСТВУЮЩЕГО АКТЁРА");
        ballet.replaceActor(actor3, "Неизвестный");

        System.out.println("ЛИБРЕТТО");
        opera.printLibretto();
        System.out.println();
        ballet.printLibretto();
    }
}