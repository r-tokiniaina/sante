package app.medicall.controller;

import app.medicall.entity.Patient;
import app.medicall.entity.Role;
import app.medicall.exception.AppException;
import app.medicall.service.PatientService;
import app.medicall.service.SexeService;
import dev.tkspring.ModelAndView;
import dev.tkspring.annotation.Controller;
import dev.tkspring.annotation.RequireRoles;
import dev.tkspring.annotation.Url;
import dev.tkspring.constant.HttpMethod;
import java.util.Optional;

@Controller
public class PatientController {

    @Url("/patients")
    public ModelAndView liste() throws AppException {
        ModelAndView mav = new ModelAndView("patient/liste");
        mav.set("patients", PatientService.findAll());
        return mav;
    }

    @Url("/patients/fiche")
    public ModelAndView fiche(Integer id) throws AppException {
        ModelAndView mav;
        try {
            Optional<Patient> patient = PatientService.findById(id);
            if (patient.isEmpty()) {
                throw new AppException("Patient #" + id + " introuvable");
            }
            mav = new ModelAndView("patient/fiche");
            mav.set("patient", patient.get());
        }
        catch (AppException e) {
            mav = liste();
            mav.set("error", e);
        }
        return mav;
    }

    @Url("/patients/nouveau")
    @RequireRoles({Role.CODE_MEDECIN})
    public ModelAndView nouveau() throws AppException {
        ModelAndView mav = formulaire();
        mav.set("action", "nouveau");
        return mav;
    }

    @Url("/patients/changement")
    @RequireRoles({Role.CODE_MEDECIN})
    public ModelAndView changement(Integer id) throws AppException {
        ModelAndView mav = formulaire();
        mav.set("action", "changement");
        mav.set("patient", PatientService.findById(id).get());
        return mav;
    }

    private ModelAndView formulaire() throws AppException {
        ModelAndView mav = new ModelAndView("patient/formulaire");
        mav.set("sexes", SexeService.findAll());
        return mav;
    }

    @Url(method = HttpMethod.POST, value = "/patients/nouveau")
    @RequireRoles({Role.CODE_MEDECIN})
    public ModelAndView postNouveau(Patient patient) throws AppException {
        ModelAndView mav;
        try {
            patient = PatientService.insert(patient);
            mav = new ModelAndView("action");
            mav.set("redirection", "/patients/fiche?id=" + patient.getId());
            mav.set("success", "Patient #" + patient.getId() + " ajouté");
        }
        catch (AppException e) {
            mav = nouveau();
            mav.set("error", e);
            mav.set("patient", patient);
        }
        return mav;
    }

    @Url(method = HttpMethod.POST, value = "/patients/changement")
    @RequireRoles({Role.CODE_MEDECIN})
    public ModelAndView postChangement(Patient patient) throws AppException {
        ModelAndView mav;
        try {
            patient = PatientService.update(patient);
            mav = new ModelAndView("action");
            mav.set("redirection", "/patients/fiche?id=" + patient.getId());
            mav.set("success", "Patient #" + patient.getId() + " modifié");
        }
        catch (AppException e) {
            mav = changement(patient.getId());
            mav.set("error", e);
            mav.set("patient", patient);
        }
        return mav;
    }

    @Url(method = HttpMethod.GET, value = "/patients/suppression")
    @RequireRoles({Role.CODE_MEDECIN})
    public ModelAndView suppression(Integer id) throws AppException {
        ModelAndView mav;
        try {
            PatientService.deleteById(id);
            mav = new ModelAndView("action");
            mav.set("redirection", "/patients");
            mav.set("success", "Patient #" + id + " supprimé");
        }
        catch (AppException e) {
            mav = fiche(id);
            mav.set("error", e);
        }
        return mav;
    }
}
