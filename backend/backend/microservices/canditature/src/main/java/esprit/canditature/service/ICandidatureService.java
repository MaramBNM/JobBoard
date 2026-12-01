package esprit.canditature.service;

import esprit.canditature.dto.CandidatureRequest;
import esprit.canditature.dto.CandidatureResponse;

public interface ICandidatureService {
    CandidatureResponse add(CandidatureRequest request);
}