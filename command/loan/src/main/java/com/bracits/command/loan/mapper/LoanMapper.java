package com.bracits.command.loan.mapper;

import com.bracits.command.loan.domain.Loan;
import com.bracits.shared.dto.LoanDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface LoanMapper {

    @Mapping(target = "loanId", ignore = true)
    Loan toDomain(LoanDto loanDto);

    LoanDto toDto(Loan loan);

}
