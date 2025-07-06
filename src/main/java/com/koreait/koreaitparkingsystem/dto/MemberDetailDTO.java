package com.koreait.koreaitparkingsystem.dto;

import lombok.*;

@Data
@Builder
@AllArgsConstructor
@ToString
@NoArgsConstructor
public class MemberDetailDTO {

        private MonthlyMemberDTO member;
        private boolean isAnnual;
        private int monthlyFee;

}
