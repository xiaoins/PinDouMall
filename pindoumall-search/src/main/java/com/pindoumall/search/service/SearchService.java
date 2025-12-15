package com.pindoumall.search.service;

import com.pindoumall.search.vo.HotSearchVO;
import java.util.List;

public interface SearchService {
    void recordSearch(Long userId, String keyword, Integer resultCount);
    List<HotSearchVO> getHotSearchList(int limit);
    List<String> getSearchHistory(Long userId, int limit);
    void clearSearchHistory(Long userId);
}
