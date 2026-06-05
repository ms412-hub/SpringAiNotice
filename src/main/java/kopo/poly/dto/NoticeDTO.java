package kopo.poly.dto;


import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class NoticeDTO {

    private int noticeSeq;
    private String userName;
    private String title;
    private String regDt;
    private String contents;

}
