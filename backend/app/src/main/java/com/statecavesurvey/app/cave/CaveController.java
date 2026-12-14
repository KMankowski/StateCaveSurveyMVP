package com.statecavesurvey.app.cave;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.springframework.data.web.PagedModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/cave")
class CaveController {

  private final CaveService caveService;

  CaveController(CaveService caveService) {
    this.caveService = caveService;
  }

  @GetMapping
  PagedModel<CaveSummaryResponse> getCaves(
      @RequestParam(defaultValue = "0") @Min(0) int page,
      @RequestParam(defaultValue = "20") @Min(1) @Max(100) int limit) {
    return new PagedModel<>(caveService.getCaveSummaries(page, limit));
  }

  @GetMapping("/{externalId}")
  CaveDetailResponse getCave(@PathVariable String externalId) {
    return caveService.getCaveDetail(externalId);
  }
}
