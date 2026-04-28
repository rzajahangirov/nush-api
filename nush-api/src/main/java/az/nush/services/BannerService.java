package az.nush.services;

import az.nush.dtos.banner.BannerCreateDto;
import az.nush.dtos.banner.BannerResponseDto;
import az.nush.dtos.banner.BannerUpdateDto;
import jakarta.validation.Valid;

import java.util.List;

public interface BannerService {
    BannerResponseDto createBanner(@Valid BannerCreateDto request);

    BannerResponseDto updateBanner(Long id, @Valid BannerUpdateDto request);

    List<BannerResponseDto> getActiveBanners();

    List<BannerResponseDto> getInactiveBanners();

    void deleteBanner(Long id);

    BannerResponseDto changeStatus(Long id, Boolean active);
}
