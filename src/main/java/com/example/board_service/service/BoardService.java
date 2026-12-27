package com.example.board_service.service;

import com.example.board_service.client.UserClient;
import com.example.board_service.domain.Board;
import com.example.board_service.domain.BoardRepository;
import com.example.board_service.dto.BoardResponseDto;
import com.example.board_service.dto.CreateBoardRequestDto;
import com.example.board_service.dto.UserDto;
import com.example.board_service.dto.UserResponseDto;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class BoardService {

    private final BoardRepository boardRepository;
    private final UserClient userClient;

    public BoardService(BoardRepository boardRepository, UserClient userClient) {
        this.boardRepository = boardRepository;
        this.userClient = userClient;
    }

    @Transactional
    public void create(CreateBoardRequestDto createBoardRequestDto){
        Board board = new Board(
                createBoardRequestDto.getTitle(),
                createBoardRequestDto.getContent(),
                createBoardRequestDto.getUserId()
        );
        this.boardRepository.save(board);
    }

    public BoardResponseDto getBoard(Long userId) {
        // 게시글 불러오기
        Board board = boardRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("게시글을 찾을 수 없습니다."));

        // user-service로부터 사용자 정보 불러오기
        UserResponseDto userResponseDto = userClient.fetchUser(board.getUserId());

        // 응답값 조회하기
        UserDto userDto = new UserDto(
                userResponseDto.getUserId(),
                userResponseDto.getName()
        );
        BoardResponseDto boardResponseDto = new BoardResponseDto(
                board.getBoardId(),
                board.getTitle(),
                board.getContent(),
                userDto
        );
        return boardResponseDto;
    }
}
