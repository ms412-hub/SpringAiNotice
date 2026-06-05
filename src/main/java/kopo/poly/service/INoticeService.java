package kopo.poly.service;

import kopo.poly.dto.NoticeDTO;

import java.util.List;

public interface INoticeService {

    List<NoticeDTO> insertNotice(NoticeDTO pDTO) throws Exception;

    List<NoticeDTO> updateNotice(NoticeDTO pDTO) throws Exception;

    List<NoticeDTO> deleteNotice(NoticeDTO pDTO) throws Exception;

    List<NoticeDTO> selectNotice(NoticeDTO pDTO) throws Exception;

}
