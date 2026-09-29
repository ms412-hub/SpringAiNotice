package kopo.poly.service.impl;

import kopo.poly.dto.NoticeDTO;
import kopo.poly.mapper.INoticeMapper;
import kopo.poly.service.INoticeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Slf4j
@RequiredArgsConstructor
@Service
public class NoticeService implements INoticeService {

    private final INoticeMapper noticeMapper;

    @Override
    public List<NoticeDTO> insertNotice(NoticeDTO pDTO) throws Exception {

        String className = this.getClass().getName();
        log.info("{}.insertStudent Start!", className);

        Optional<NoticeDTO> res = Optional.ofNullable(
                noticeMapper.getNotice(pDTO)
        );

        if (res.isEmpty()) {
            noticeMapper.insertNotice(pDTO);
            log.info("학생 등록 완료 - ID: {}", pDTO.getNoticeSeq());
        } else {
            log.warn("이미 존재하는 ID: {}", pDTO.getNoticeSeq());
        }



        List<NoticeDTO> rList = Optional.ofNullable(
                noticeMapper.getNoticeList()
                ).orElseGet(ArrayList::new);

        log.info("{}.insertnd!", className);
        return rList;
    }

    @Override
    public List<NoticeDTO> updateNotice(NoticeDTO pDTO) throws Exception {

        String className = this.getClass().getName();
        log.info("{}.updateStart!", className);

        Optional<NoticeDTO> res = Optional.ofNullable(noticeMapper.getNotice(pDTO));

        if (res.isPresent()) {
            noticeMapper.updateNotice(pDTO);

            log.info("{}님이 수정되었습니다.", pDTO.getNoticeSeq());
        } else {
            log.warn("수정 실패 - 존재하지 않는 회원입니다: {}", pDTO.getNoticeSeq());
        }


        List<NoticeDTO> rList = Optional.ofNullable(
                noticeMapper.getNoticeList()
        ).orElseGet(ArrayList::new);

        log.info("{}.update!", className);

        return rList;
    }

    @Override
    public List<NoticeDTO> selectNotice(NoticeDTO pDTO) throws Exception {

        String className = this.getClass().getName();
        log.info("{}.insert start!",className);

           List<NoticeDTO> rList = Optional.ofNullable(
            noticeMapper.getNoticeList()
        ).orElseGet(ArrayList::new);

        log.info("{}.insert End!",className);
        return rList;

    }


    @Override
    public List<NoticeDTO> deleteNotice(NoticeDTO pDTO) throws Exception {


        String className = this.getClass().getName();
        log.info("{}.deleteStart!", className);


        Optional<NoticeDTO> res = Optional.ofNullable(
                noticeMapper.getNotice(pDTO)
        );
        if (res.isPresent()) {
            noticeMapper.deleteNotice(pDTO);


            log.info("{}님이 삭제되었습니다.", pDTO.getNoticeSeq());

        } else {
            log.warn("삭제 실패 - 존재하지 않는 회원입니다: {}", pDTO.getNoticeSeq());
        }


        List<NoticeDTO> rList = Optional.ofNullable(
                noticeMapper.getNoticeList()
        ).orElseGet(ArrayList::new);


        log.info("{}.deleteEnd!", className);

        return rList;
    }

}