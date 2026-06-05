package com.mt5.admin.controller;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.mt5.admin.common.Result;
import com.mt5.admin.entity.Settlement;
import com.mt5.admin.service.SettlementService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/settlement")
@RequiredArgsConstructor
public class SettlementController {
    private final SettlementService service;

    @GetMapping
    public Result<IPage<Settlement>> list(@RequestParam(defaultValue = "1") Integer pageNum, 
                                      @RequestParam(defaultValue = "10") Integer pageSize) {
        return Result.success(service.page(new Page<>(pageNum, pageSize)));
    }

    @PostMapping
    public Result<Void> add(@RequestBody Settlement entity) {
        entity.setCreateTime(LocalDateTime.now());
        service.save(entity);
        return Result.success();
    }

    @PutMapping("/{id}")
    public Result<Void> update(@PathVariable Long id, @RequestBody Settlement entity) {
        entity.setId(id);
        service.updateById(entity);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        service.removeById(id);
        return Result.success();
    }
}
