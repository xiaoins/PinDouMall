package com.pindoumall.search.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.pindoumall.search.entity.HotSearch;
import com.pindoumall.search.entity.SearchLog;
import com.pindoumall.search.mapper.HotSearchMapper;
import com.pindoumall.search.mapper.SearchLogMapper;
import com.pindoumall.search.service.SearchService;
import com.pindoumall.search.vo.HotSearchVO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class SearchServiceImpl implements SearchService {

    private final SearchLogMapper searchLogMapper;
    private final HotSearchMapper hotSearchMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void recordSearch(Long userId, String keyword, Integer resultCount) {
        // 记录搜索日志
        SearchLog searchLog = new SearchLog();
        searchLog.setUserId(userId);
        searchLog.setKeyword(keyword);
        searchLog.setResultCount(resultCount);
        searchLog.setSearchTime(LocalDateTime.now());
        searchLogMapper.insert(searchLog);

        // 更新热搜词
        HotSearch hotSearch = hotSearchMapper.selectOne(
                new LambdaQueryWrapper<HotSearch>().eq(HotSearch::getKeyword, keyword)
        );
        if (hotSearch == null) {
            hotSearch = new HotSearch();
            hotSearch.setKeyword(keyword);
            hotSearch.setSearchCount(1);
            hotSearchMapper.insert(hotSearch);
        } else {
            hotSearch.setSearchCount(hotSearch.getSearchCount() + 1);
            hotSearchMapper.updateById(hotSearch);
        }
        log.info("记录搜索: keyword={}", keyword);
    }

    @Override
    public List<HotSearchVO> getHotSearchList(int limit) {
        List<HotSearch> list = hotSearchMapper.selectList(
                new LambdaQueryWrapper<HotSearch>()
                        .orderByDesc(HotSearch::getSearchCount)
                        .last("LIMIT " + limit)
        );
        return list.stream().map(h -> {
            HotSearchVO vo = new HotSearchVO();
            vo.setKeyword(h.getKeyword());
            vo.setSearchCount(h.getSearchCount());
            return vo;
        }).collect(Collectors.toList());
    }

    @Override
    public List<String> getSearchHistory(Long userId, int limit) {
        List<SearchLog> logs = searchLogMapper.selectList(
                new LambdaQueryWrapper<SearchLog>()
                        .eq(SearchLog::getUserId, userId)
                        .orderByDesc(SearchLog::getSearchTime)
                        .last("LIMIT " + limit)
        );
        return logs.stream().map(SearchLog::getKeyword).distinct().collect(Collectors.toList());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void clearSearchHistory(Long userId) {
        searchLogMapper.delete(
                new LambdaQueryWrapper<SearchLog>().eq(SearchLog::getUserId, userId)
        );
        log.info("清空搜索历史: userId={}", userId);
    }
}
