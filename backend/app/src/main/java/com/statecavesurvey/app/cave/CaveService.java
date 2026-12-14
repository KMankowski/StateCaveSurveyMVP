package com.statecavesurvey.app.cave;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
class CaveService {

  private final CaveRepository caveRepository;

  CaveService(CaveRepository caveRepository) {
    this.caveRepository = caveRepository;
  }

  @Transactional(readOnly = true)
  Page<CaveSummaryResponse> getCaveSummaries(final int page, final int limit) {
    Sort sort = Sort.by(Sort.Direction.DESC, Cave::getLastUpdated).and(Sort.by(Cave::getName));
    PageRequest pageRequest = PageRequest.of(page, limit, sort);
    return caveRepository.findAll(pageRequest).map(CaveSummaryResponse::from);
  }
}
