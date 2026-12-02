public class Community extends GameLibrary
{
    private int reviewRating;
    private String reviewComment;
    private String userReview;
    private int userReviewLikes;
    private int userReviewDislikes;
    
    public Community(){
        this.reviewRating = 0;
    }
    
    public int getReviewRating(String game){
        return reviewRating;
    }
    
    
    
    public void gameRating(String game, int reviewRating){
        for(Game g : super.getLibrary()){
            if(g.getName() == game){
                if(reviewRating >= 0 && reviewRating <= 5){
                    System.out.println("valid");
                    g.setRating(reviewRating);
                    System.out.println("You reviewd " + g.getName() + " a " + reviewRating);
                }
                else{
                    System.out.println("false");
                }
            }
        }
        
        while(reviewRating > 0 && reviewRating < 5){
            if(reviewRating < 0){
                System.out.println("Input valid rating");
            }
            else if(reviewRating > 5){
                System.out.println("Input valid rating");
            }
        }
    }
}