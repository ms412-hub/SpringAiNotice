package kopo.poly.mapper;

import kopo.poly.dto.NoticeDTO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface INoticeMapper {

    List<NoticeDTO> getNoticeList() throws Exception;
    NoticeDTO getNotice(NoticeDTO pDTO) throws Exception;

    void insertNotice(NoticeDTO pDTO) throws Exception;
    void updateNotice(NoticeDTO pDTO) throws Exception;
    List<NoticeDTO> selectNotice() throws Exception;
    void deleteNotice(NoticeDTO pDTO) throws Exception;

}