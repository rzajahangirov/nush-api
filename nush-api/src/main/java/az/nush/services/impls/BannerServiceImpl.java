package az.nush.services.impls;

import az.nush.dtos.banner.BannerCreateDto;
import az.nush.dtos.banner.BannerResponseDto;
import az.nush.dtos.banner.BannerUpdateDto;
import az.nush.models.Banner;
import az.nush.repositories.BannerRepository;
import az.nush.services.BannerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class BannerServiceImpl implements BannerService {

    private final BannerRepository bannerRepository;
    private final ModelMapper modelMapper;

    @Override
    @Transactional
    public BannerResponseDto createBanner(BannerCreateDto request) {
        log.info("Banner yaradılır: {}", request.getTitle());
        Banner banner = modelMapper.map(request, Banner.class);
        banner.setIsActive(true); // Default olaraq aktiv
        return modelMapper.map(bannerRepository.save(banner), BannerResponseDto.class);
    }

    @Override
    @Transactional
    public BannerResponseDto updateBanner(Long id, BannerUpdateDto request) {
        log.info("Banner update edilir, ID: {}", id);
        Banner banner = bannerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Banner tapılmadı!"));

        modelMapper.map(request, banner);
        return modelMapper.map(bannerRepository.save(banner), BannerResponseDto.class);
    }

    @Override
    @Transactional(readOnly = true)
    public List<BannerResponseDto> getActiveBanners() {
        return bannerRepository.findAllByIsActive(true).stream()
                .map(b -> modelMapper.map(b, BannerResponseDto.class))
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<BannerResponseDto> getInactiveBanners() {
        return bannerRepository.findAllByIsActive(false).stream()
                .map(b -> modelMapper.map(b, BannerResponseDto.class))
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void deleteBanner(Long id) {
        log.warn("Banner silinir, ID: {}", id);
        Banner banner = bannerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Silinəcək banner tapılmadı"));
        bannerRepository.delete(banner);
    }

    @Override
    @Transactional
    public BannerResponseDto changeStatus(Long id, Boolean status) {
        Banner banner = bannerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Banner tapılmadı"));
        banner.setIsActive(status);
        return modelMapper.map(bannerRepository.save(banner), BannerResponseDto.class);
    }
}