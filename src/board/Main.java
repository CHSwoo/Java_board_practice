package board;
import board.Post;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("이름을 입력해주세요.");
        String nickName = sc.nextLine();

        System.out.println("게시글 제목을 입력해주세요.");
        String title = sc.nextLine();

        System.out.println("내용을 입력해주세요(500자 이내).");
        String disc = sc.nextLine();

        while(disc.length() > 500) {
            System.out.println("500자 이내로 작성해 주세요.");
            disc = sc.nextLine();
        }

        Post post = new Post(title, nickName, disc);

        System.out.println(post.getNickName());

        System.out.println(post.getTitle());

        System.out.println(post.getDisc());

    }
}