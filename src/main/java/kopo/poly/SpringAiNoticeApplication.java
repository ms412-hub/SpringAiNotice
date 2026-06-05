package kopo.poly;

import kopo.poly.dto.NoticeDTO;
import kopo.poly.service.INoticeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;
import java.util.Scanner;

@Slf4j
@RequiredArgsConstructor
@SpringBootApplication
public class SpringAiNoticeApplication implements CommandLineRunner {

    private final INoticeService noticeService;

    public static void main(String[] args) {

        SpringApplication.run(SpringAiNoticeApplication.class, args);
    }


    @Override
    public void run(String... args) throws Exception {
        Scanner s = new Scanner(System.in);
        int num;
        NoticeDTO pDTO;
        List<NoticeDTO> rList;


            while (true) {
                System.out.println("공지사항 전체조회 : 1 / 등록 : 2 / 수정 : 3 / 삭제 : 4");
                num = s.nextInt();
                s.nextLine();

                switch (num) {
                    case 1:
                        pDTO = new NoticeDTO();
                        rList = noticeService.selectNotice(pDTO);
                        rList.forEach(dto -> {
                            log.info("글 번호: " + dto.getNoticeSeq());

                            log.info("글 제목: " + dto.getTitle());

                            log.info("글 내용: " + dto.getContents());

                            log.info("글 작성자: " + dto.getUserName());

                            log.info("글 작성일: " + dto.getRegDt());

                        });
                        break;
                    case 2:
                        pDTO = new NoticeDTO();
                        log.info("시작");

                        System.out.print("공지사항 제목을 입력하세요:");
                        pDTO.setTitle(s.next());

                        System.out.print("내용을 입력하세요:");
                        pDTO.setContents(s.next());

                        System.out.print("작성자를 입력하세요:");
                        pDTO.setUserName(s.next());

                        noticeService.insertNotice(pDTO);
                        log.info("끝");

                        break;
                    case 3:
                        log.info("시작");
                        pDTO = new NoticeDTO();

                        System.out.print("수정할 글번호를 입력하세요.");
                        pDTO.setNoticeSeq(s.nextInt());

                        System.out.print("공지사항 제목을 입력하세요.");
                        pDTO.setTitle(s.next());

                        System.out.print("공지사항 내용을 입력하세요.");
                        pDTO.setContents(s.next());

                        System.out.print("공지사항 작성자를 입력하세요.");
                        pDTO.setUserName(s.next());

                        noticeService.updateNotice(pDTO);
                        log.info("끝");

                        break;
                        case 4:

                        pDTO = new NoticeDTO();

                        log.info("삭제할 글번호를 입력하세요.");
                        pDTO.setNoticeSeq(s.nextInt());

                        noticeService.deleteNotice(pDTO);

                        break;
                    default:
                        log.info("문제있음");
                }
                break;
                }

                s.close();
            }


}



