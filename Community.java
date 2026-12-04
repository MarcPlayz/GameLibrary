public class Community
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
    
    // when adding game to library, needs to rate it
    // public void gameRating(String game, int reviewRating){
        // for(Game g : super.getLibrary()){
            // if(g.getName().equals(game)){
                // if(reviewRating >= 0 && reviewRating <= 5){
                    // System.out.println("valid");
                    // g.setRating(reviewRating);
                    // System.out.println("You reviewd " + g.getName() + " a " + reviewRating);
                // }
                // else{
                    // System.out.println("input a valid rating");
                // }
            // }
        // }
    // }
}