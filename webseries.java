class webseries{
    String name;
    String genre;
    int seasons;
    episodes[] eps;
    int ep=0;
    int duration;
    webseries(String name, String genre, episodes[] eps){
        this.name = name;
        this.genre = genre;
        this.eps = eps;
    }

    void add(String name, String genre, int duration){
        this.duration=duration;
        this.name=name;
        this.genre=genre;
        eps[ep] = new episodes(name,genre,duration);
        ep++;
    }    
}