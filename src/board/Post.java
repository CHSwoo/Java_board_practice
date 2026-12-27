package board;

public class Post {
    //다른 파일에서 값이 변경돼도 변경된 그 값을 유지하기 위해 필드에 선언
    private String title;

    public String getTitle() {
        return title;
    }

    private String nickName;

    public String getNickName() {
        return nickName;
    }

    private String disc;

    public String getDisc() {
        return disc;
    }

    public Post(String title, String nickName, String disc) {

        this.title = title;
        this.nickName = nickName;
        this.disc = disc;
    }
}