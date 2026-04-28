package az.nush.controllers;

import az.nush.dtos.banner.BannerCreateDto;
import az.nush.dtos.banner.BannerResponseDto;
import az.nush.dtos.banner.BannerUpdateDto;
import az.nush.services.BannerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/banners")
@RequiredArgsConstructor
public class BannerController {

    private final BannerService bannerService;

    // CREATE
    @PostMapping("/create")
    public ResponseEntity<BannerResponseDto> create(@Valid @RequestBody BannerCreateDto request) {
        return new ResponseEntity<>(bannerService.createBanner(request), HttpStatus.CREATED);
    }

    // UPDATE
    @PutMapping("/update/{id}")
    public ResponseEntity<BannerResponseDto> update(@PathVariable Long id,
                                                 @Valid @RequestBody BannerUpdateDto request) {
        return ResponseEntity.ok(bannerService.updateBanner(id, request));
    }

    // READ ACTIVE
    @GetMapping("/list/active")
    public ResponseEntity<List<BannerResponseDto>> getAllActive() {
        return ResponseEntity.ok(bannerService.getActiveBanners());
    }

    // READ INACTIVE
    @GetMapping("/list/inactive")
    public ResponseEntity<List<BannerResponseDto>> getAllInactive() {
        return ResponseEntity.ok(bannerService.getInactiveBanners());
    }

    // DELETE
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        bannerService.deleteBanner(id);
        return ResponseEntity.ok("Banner uğurla silindi");
    }

    // TOGGLE STATUS (Explicit)
    @PatchMapping("/status/{id}")
    public ResponseEntity<BannerResponseDto> updateStatus(@PathVariable Long id,
                                                       @RequestParam Boolean active) {
        return ResponseEntity.ok(bannerService.changeStatus(id, active));
    }
}