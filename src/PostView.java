// View
public class PostView {
    public void display(Post post) {
        System.out.println(post.getAuthor() + " posted : " + post.getContent());
        System.out.println("number of comments : " + post.getCommentCount());
        for (Comment comment : post.getComments()) {
            System.out.println(comment.getAuthor() + " commented : " + comment.getContent());
        }
    }
}
