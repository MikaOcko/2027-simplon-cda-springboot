package fr.simplon.domedespuys.controller;

import com.fasterxml.jackson.annotation.JsonView;
import fr.simplon.domedespuys.dto.BrandDTO;
import fr.simplon.domedespuys.dto.records.PageResponse;
import fr.simplon.domedespuys.entity.Brand;
import fr.simplon.domedespuys.interfaces.IBrandService;
import fr.simplon.domedespuys.view.BrandView;
import fr.simplon.domedespuys.view.ExceptionView;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/brand")
public class BrandRestController {
    private final IBrandService brandService;

    @GetMapping
    @JsonView(BrandView.BrandListView.class)
    public PageResponse<Brand> getBrands(
            @PageableDefault(size = 20, sort = "label")
            Pageable pageable
    ){
        return PageResponse.of(brandService.getCollection(pageable));
        /*
        return brandService.getCollection(
                pageable.getPageNumber(),
                pageable.getPageSize()
        );
        */
    }

    @GetMapping("/{id}")
    @JsonView(BrandView.BrandDetailView.class)
    public Brand getBrandById(@PathVariable String id){
        return brandService.getById(id);
    }

    @PostMapping
    @JsonView(BrandView.BrandDetailView.class)
    public Brand createBrand(@Valid @RequestBody BrandDTO dto) {
        return brandService.create(dto);
    }

    @PutMapping("/{id}")
    @JsonView(BrandView.BrandDetailView.class)
    public Brand updateBrand(@PathVariable String id, @Valid @RequestBody BrandDTO dto) {
        return brandService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @JsonView({BrandView.BrandDetailView.class, ExceptionView.ExceptionViewFull.class})
    public boolean delete(@PathVariable String id) {
        return brandService.delete(id);
    }
}
