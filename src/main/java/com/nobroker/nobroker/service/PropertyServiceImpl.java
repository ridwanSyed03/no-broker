package com.nobroker.nobroker.service;

import com.nobroker.nobroker.dto.*;
import com.nobroker.nobroker.entity.Property;
import com.nobroker.nobroker.entity.User;
import com.nobroker.nobroker.repository.PropertyRepository;
import com.nobroker.nobroker.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PropertyServiceImpl implements PropertyService {
    private final PropertyRepository propertyRepository;
    private final UserRepository userRepository;
    public PropertyServiceImpl(PropertyRepository propertyRepository, UserRepository userRepository) {
        this.propertyRepository = propertyRepository;
        this.userRepository = userRepository;
    }

    @Override
    public Property saveProperty(Property property) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String phoneNo = auth.getName();
        User user = userRepository.findByPhone(phoneNo).get();
        property.setUser(user);
        return propertyRepository.save(property);
    }

    @Override
    public List<Property> fetchCommercialList(CommercialRequestDto commercialRequestDto, String propertyAd) {
        List<String> locations = commercialRequestDto.getLocation();
        if (commercialRequestDto.getFurnishing() != null && commercialRequestDto.getFurnishing().isEmpty()) {
            commercialRequestDto.setFurnishing(null);
        }
        if (commercialRequestDto.getParking() != null && commercialRequestDto.getParking().isEmpty()) {
            commercialRequestDto.setParking(null);
        }
        if (locations != null && locations.isEmpty()) {
            commercialRequestDto.setLocation(null);
        } else if (locations != null) {
            commercialRequestDto.setLocation(
                    locations.stream()
                            .filter(loc -> loc != null)
                            .map(String::toLowerCase)
                            .collect(Collectors.toList())
            );
        }
        return propertyRepository.fetchCommercialRentList(
                commercialRequestDto.getCity(),
                commercialRequestDto.getMinRent(),
                commercialRequestDto.getMaxRent(),
                commercialRequestDto.getMinArea(),
                commercialRequestDto.getMaxArea(),
                commercialRequestDto.getFurnishing(),
                commercialRequestDto.getParking(),
                commercialRequestDto.getLocation(),
                propertyAd
        );
    }

    @Override
    public List<Property> fetchResidentialList(ResidentialRequestDto residentialRequestDto, String type) {
        List<String> locations = residentialRequestDto.getLocation();
        if (locations != null && locations.isEmpty()) {
            residentialRequestDto.setLocation(null);
        } else if (locations != null) {
            residentialRequestDto.setLocation(
                    locations.stream()
                            .filter(loc -> loc != null)
                            .map(String::toLowerCase)
                            .collect(Collectors.toList())
            );
        }
        return propertyRepository.fetchResidentialList(
                residentialRequestDto.getCity(),
                residentialRequestDto.getLocation(),
                residentialRequestDto.getBhkTypes(),
                residentialRequestDto.getMinRent(),
                residentialRequestDto.getMaxRent(),
                residentialRequestDto.getLeaseType(),
                residentialRequestDto.getBuildingType(),
                residentialRequestDto.getFurnishing(),
                residentialRequestDto.getParking(),
                type
        );
    }

    @Override
    public List<Property> fetchSaleList() {
        return propertyRepository.findAll();
    }

    @Override
    public Property getCommercialDetailsById(Long propertyId) {
        return propertyRepository.findById(propertyId).orElse(null);
    }

    @Override
    public Property getResidentialDetailsById(Long propertyId) {
        return propertyRepository.findById(propertyId).orElse(null);
    }

    @Override
    public List<Property> fetchLandPlotList(LandPlotRequestDto landPlotRequestDto) {
        List<String> locations = landPlotRequestDto.getLocation();
        if (locations != null && locations.isEmpty()) {
            landPlotRequestDto.setLocation(null);
        } else if (locations != null) {
            landPlotRequestDto.setLocation(
                    locations.stream()
                            .filter(loc -> loc != null)
                            .map(String::toLowerCase)
                            .collect(Collectors.toList())
            );
        }

        String checkPhoto = "0";
        String boundaryWall = "0";
        if (landPlotRequestDto.getShownOnly() != null && landPlotRequestDto.getShownOnly().contains("With Photos")) {
            checkPhoto = "1";
        }
        if (landPlotRequestDto.getShownOnly() != null && landPlotRequestDto.getShownOnly().contains("Having Boundary Wall")) {
            boundaryWall = "1";
        }

        return propertyRepository.fetchLandPlotList(
                landPlotRequestDto.getLocation(),
                landPlotRequestDto.getMinRent(),
                landPlotRequestDto.getMaxRent(),
                landPlotRequestDto.getMinArea(),
                landPlotRequestDto.getMaxArea(),
                checkPhoto,
                boundaryWall
        );
    }

    @Override
    public List<Property> fetchPgList(PgRequestDto pgRequestDto) {
        String checkPhoto = "0";
        if (pgRequestDto.getShownOnly() != null && pgRequestDto.getShownOnly().contains("With Photos")) {
            checkPhoto = "1";
        }
        List<String> locations = pgRequestDto.getLocation();
        if (locations != null && locations.isEmpty()) {
            pgRequestDto.setLocation(null);
        } else if (locations != null) {
            pgRequestDto.setLocation(
                    locations.stream()
                            .filter(loc -> loc != null)
                            .map(String::toLowerCase)
                            .collect(Collectors.toList())
            );
        }
        return propertyRepository.fetchPgList(
                pgRequestDto.getPgFor(),
                pgRequestDto.getRoomType(),
                pgRequestDto.getPreferredFor(),
                pgRequestDto.getLocation(),
                pgRequestDto.getMinRent(),
                pgRequestDto.getMaxRent(),
                checkPhoto
        );
    }

    @Override
    public String fetchSearchScreen(SearchRequestDto searchRequestDto, Model model) {
        String screen = "error";
        if (searchRequestDto.getSearchType().equalsIgnoreCase("commercial")) {
            CommercialRequestDto commercialRequestDto = new CommercialRequestDto();
            commercialRequestDto.setCity(searchRequestDto.getCity());
            if (searchRequestDto.getSearchQuery() != null && !searchRequestDto.getSearchQuery().isEmpty()) {
                List<String> locations = new ArrayList<>();
                locations.add(searchRequestDto.getSearchQuery());
                commercialRequestDto.setLocation(locations);
            }
            if (searchRequestDto.getPropertyType() != null && !searchRequestDto.getPropertyType().isEmpty()) {
                List<String> propertyTypes = new ArrayList<>();
                propertyTypes.add(searchRequestDto.getPropertyType());
                commercialRequestDto.setPropertyTypes(propertyTypes);
            }
            model.addAttribute("selectedFilters", commercialRequestDto);
            if (searchRequestDto.getSubSearch().equalsIgnoreCase("Buy")) {
                screen = "property/commercial/buy";
            } else if (searchRequestDto.getSubSearch().equalsIgnoreCase("Rent")) {
                screen = "property/commercial/rent";
            }
        } else if (searchRequestDto.getSearchType().equalsIgnoreCase("buy")) {
            if (searchRequestDto.getSubSearch().equalsIgnoreCase("full")) {
                ResidentialRequestDto residentialRequestDto = new ResidentialRequestDto();
                residentialRequestDto.setCity(searchRequestDto.getCity());
                if (searchRequestDto.getLocation() != null && !searchRequestDto.getLocation().isEmpty()) {
                    List<String> locations = new ArrayList<>(searchRequestDto.getLocation());
                    //locations.add(searchRequestDto.getLocation());
                    residentialRequestDto.setLocation(locations);
                }
                if (searchRequestDto.getBhkType() != null && !searchRequestDto.getBhkType().isEmpty()) {
                    List<String> bhkTypes = new ArrayList<>();
                    bhkTypes.add(searchRequestDto.getBhkType());
                    residentialRequestDto.setBhkTypes(bhkTypes);
                }
                if (searchRequestDto.getPropertyStatus() != null && !searchRequestDto.getPropertyStatus().isEmpty()) {
                    List<String> leaseTypes = new ArrayList<>();
                    leaseTypes.add(searchRequestDto.getPropertyStatus());
                    residentialRequestDto.setLeaseType(leaseTypes);
                }
                model.addAttribute("filters", residentialRequestDto);
                screen = "property/sale";
            } else if (searchRequestDto.getSubSearch().equalsIgnoreCase("land")) {
                LandPlotRequestDto landPlotRequestDto = new LandPlotRequestDto();
                landPlotRequestDto.setCity(searchRequestDto.getCity());
                if (searchRequestDto.getSearchQuery() != null && !searchRequestDto.getSearchQuery().isEmpty()) {
                    List<String> locations = new ArrayList<>();
                    locations.add(searchRequestDto.getSearchQuery());
                    landPlotRequestDto.setLocation(locations);
                }
                model.addAttribute("selectedFilters", landPlotRequestDto);
                screen = "property/plot";
            }
        } else if (searchRequestDto.getSearchType().equalsIgnoreCase("rent")) {
            if (searchRequestDto.getSubSearch().equalsIgnoreCase("full")) {
                ResidentialRequestDto residentialRequestDto = new ResidentialRequestDto();
                residentialRequestDto.setCity(searchRequestDto.getCity());
                if (searchRequestDto.getLocation() != null && !searchRequestDto.getLocation().isEmpty()) {
                    List<String> locations = new ArrayList<>(searchRequestDto.getLocation());
                    residentialRequestDto.setLocation(locations);
                }
                if (searchRequestDto.getBhkType() != null && !searchRequestDto.getBhkType().isEmpty()) {
                    List<String> bhkTypes = new ArrayList<>();
                    bhkTypes.add(searchRequestDto.getBhkType());
                    residentialRequestDto.setBhkTypes(bhkTypes);
                }
                if (searchRequestDto.getTenantType() != null && !searchRequestDto.getTenantType().isEmpty()) {
                    List<String> leaseTypes = new ArrayList<>();
                    leaseTypes.add(searchRequestDto.getTenantType());
                    residentialRequestDto.setLeaseType(leaseTypes);
                }
                model.addAttribute("filters", residentialRequestDto);
                screen = "property/rent";
            } else if (searchRequestDto.getSubSearch().equalsIgnoreCase("pg") || searchRequestDto.getSubSearch().equalsIgnoreCase("flatmates")) {
                PgRequestDto pgRequestDto = new PgRequestDto();
                pgRequestDto.setCity(searchRequestDto.getCity());
                if (searchRequestDto.getLocation() != null && !searchRequestDto.getLocation().isEmpty()) {
                    List<String> locations = new ArrayList<>();
                    locations.add(searchRequestDto.getSearchQuery());
                    pgRequestDto.setLocation(locations);
                }
                if (searchRequestDto.getTenantType() != null && !searchRequestDto.getTenantType().isEmpty()) {
                    pgRequestDto.setPgFor(searchRequestDto.getTenantType());
                }
                if (searchRequestDto.getRoomType() != null && !searchRequestDto.getRoomType().isEmpty()) {
                    List<String> roomTypes = new ArrayList<>();
                    roomTypes.add(searchRequestDto.getRoomType());
                    pgRequestDto.setRoomType(roomTypes);
                }
                model.addAttribute("selectedFilters", pgRequestDto);
                screen = "property/pg";
            }
        }
        return screen;
    }

    @Override
    public List<Property> fetchFlatmateList(FlatmateRequestDto flatmateRequestDto) {

        List<String> locations = flatmateRequestDto.getLocation();
        if (locations != null && locations.isEmpty()) {
            flatmateRequestDto.setLocation(null);
        } else if (locations != null) {
            flatmateRequestDto.setLocation(
                    locations.stream()
                            .filter(loc -> loc != null)
                            .map(String::toLowerCase)
                            .collect(Collectors.toList())
            );
        }
        return propertyRepository.fetchFlatmateList(
                flatmateRequestDto.getPropertyTypes(),
                flatmateRequestDto.getMinRent(),
                flatmateRequestDto.getMaxRent(),
                flatmateRequestDto.getFurnishing(),
                flatmateRequestDto.getLocation()
        );
    }

    @Override
    public List<Property> getProperties() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String phoneNo = auth.getName();
        return propertyRepository.findPropertiesByUserPhone(phoneNo);
    }

    @Override
    public Property getPropertyById(Long propertyId) {
        return propertyRepository.findById(propertyId).orElse(null);
    }

    @Override
    public void deleteProperty(Long propertyId) {
        propertyRepository.deleteById(propertyId);
    }
}