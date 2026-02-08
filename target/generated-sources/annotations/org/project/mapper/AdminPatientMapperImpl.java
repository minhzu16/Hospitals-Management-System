package org.project.mapper;

import javax.annotation.processing.Generated;
import org.project.entity.PatientEntity;
import org.project.entity.UserEntity;
import org.project.enums.UserStatus;
import org.project.model.request.AdminPatientUpdateRequest;
import org.project.model.response.AdminPatientDetailResponse;
import org.project.model.response.AdminPatientResponse;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-02-08T14:01:45+0700",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.45.0.v20260128-0750, environment: Java 21.0.9 (Eclipse Adoptium)"
)
@Component
public class AdminPatientMapperImpl implements AdminPatientMapper {

    @Override
    public AdminPatientResponse toResponse(PatientEntity patient) {
        if ( patient == null ) {
            return null;
        }

        AdminPatientResponse adminPatientResponse = new AdminPatientResponse();

        adminPatientResponse.setId( patient.getId() );
        adminPatientResponse.setFullName( patient.getFullName() );
        adminPatientResponse.setEmail( patient.getEmail() );
        adminPatientResponse.setPhoneNumber( patient.getPhoneNumber() );
        adminPatientResponse.setAddress( patient.getAddress() );
        adminPatientResponse.setGender( patient.getGender() );
        if ( patient.getFamilyRelationship() != null ) {
            adminPatientResponse.setFamilyRelationship( patient.getFamilyRelationship().name() );
        }
        adminPatientResponse.setBloodType( patient.getBloodType() );
        UserStatus userStatus = patientUserEntityUserStatus( patient );
        if ( userStatus != null ) {
            adminPatientResponse.setStatus( userStatus.name() );
        }

        adminPatientResponse.setDateOfBirth( patient.getBirthdate().toLocalDate() );
        adminPatientResponse.setAge( java.time.Period.between(patient.getBirthdate().toLocalDate(), java.time.LocalDate.now()).getYears() );

        return adminPatientResponse;
    }

    @Override
    public AdminPatientDetailResponse toDetailResponse(PatientEntity patient) {
        if ( patient == null ) {
            return null;
        }

        AdminPatientDetailResponse.AdminPatientDetailResponseBuilder adminPatientDetailResponse = AdminPatientDetailResponse.builder();

        adminPatientDetailResponse.address( patient.getAddress() );
        adminPatientDetailResponse.avatarUrl( patient.getAvatarUrl() );
        adminPatientDetailResponse.bloodType( patient.getBloodType() );
        adminPatientDetailResponse.email( patient.getEmail() );
        adminPatientDetailResponse.familyRelationship( patient.getFamilyRelationship() );
        adminPatientDetailResponse.fullName( patient.getFullName() );
        adminPatientDetailResponse.gender( patient.getGender() );
        adminPatientDetailResponse.id( patient.getId() );
        adminPatientDetailResponse.phoneNumber( patient.getPhoneNumber() );

        return adminPatientDetailResponse.build();
    }

    @Override
    public AdminPatientUpdateRequest toUpdateRequest(PatientEntity patient) {
        if ( patient == null ) {
            return null;
        }

        AdminPatientUpdateRequest adminPatientUpdateRequest = new AdminPatientUpdateRequest();

        adminPatientUpdateRequest.setAddress( patient.getAddress() );
        adminPatientUpdateRequest.setBloodType( patient.getBloodType() );
        adminPatientUpdateRequest.setEmail( patient.getEmail() );
        adminPatientUpdateRequest.setFamilyRelationship( patient.getFamilyRelationship() );
        adminPatientUpdateRequest.setFullName( patient.getFullName() );
        adminPatientUpdateRequest.setGender( patient.getGender() );
        adminPatientUpdateRequest.setPhoneNumber( patient.getPhoneNumber() );

        return adminPatientUpdateRequest;
    }

    @Override
    public void updatePatientFromRequest(AdminPatientUpdateRequest request, PatientEntity entity) {
        if ( request == null ) {
            return;
        }

        entity.setAddress( request.getAddress() );
        entity.setBloodType( request.getBloodType() );
        entity.setEmail( request.getEmail() );
        entity.setFamilyRelationship( request.getFamilyRelationship() );
        entity.setFullName( request.getFullName() );
        entity.setGender( request.getGender() );
        entity.setPhoneNumber( request.getPhoneNumber() );
    }

    private UserStatus patientUserEntityUserStatus(PatientEntity patientEntity) {
        if ( patientEntity == null ) {
            return null;
        }
        UserEntity userEntity = patientEntity.getUserEntity();
        if ( userEntity == null ) {
            return null;
        }
        UserStatus userStatus = userEntity.getUserStatus();
        if ( userStatus == null ) {
            return null;
        }
        return userStatus;
    }
}
