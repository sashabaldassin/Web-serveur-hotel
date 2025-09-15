package com.uca.gui;

import com.uca.core.AppartCore;
import com.uca.core.OccupationCore;
import com.uca.core.SyndicatCore;
import com.uca.dao.AppartDAO;
import freemarker.template.Configuration;
import freemarker.template.Template;
import freemarker.template.TemplateException;

import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.util.HashMap;
import java.util.Map;

public class AppartGUI {

    /**
     * getAllApparts.
     * @param admin indication si l'utilisateur est un administrateur.
     * @return la page affichant la liste de tous les appartements.
     * @throws IOException en cas d'erreur de sortie.
     * @throws TemplateException en cas d'erreur du FreeMarker.
     */
    public static String getAllApparts(boolean admin) throws IOException, TemplateException {
        Configuration configuration = _FreeMarkerInitializer.getContext();

        Map<String, Object> input = new HashMap<>();

        input.put("admin", admin);
        input.put("appartements", AppartCore.getAllApparts());

        Writer output = new StringWriter();
        Template template = configuration.getTemplate("appartements/appartements.ftl");
        template.setOutputEncoding("UTF-8");
        template.process(input, output);

        return output.toString();
    }

    /**
     * getApparts.
     * @param id l'identifiant de l'appartement.
     * @param admin si l'utilisateur est administrateur.
     * @return la page affichant les appartements d'un immeuble.
     * @throws IOException en cas d'erreur de sortie.
     * @throws TemplateException en cas d'erreur de FreeMarker.
     */
    public static String getApparts(int id, boolean admin) throws IOException, TemplateException {
        Configuration configuration = _FreeMarkerInitializer.getContext();

        Map<String, Object> input = new HashMap<>();

        input.put("admin", admin);
        input.put("appartements", AppartCore.getListeAppart(id));

        Writer output = new StringWriter();
        Template template = configuration.getTemplate("appartements/appartements.ftl");
        template.setOutputEncoding("UTF-8");
        template.process(input, output);

        return output.toString();
    }


    /**
     * getListeAppart.
     * @param id l'identifiant d'un immeuble.
     * @param personne l'utilisateur.
     * @param admin si l'utilisateur est un administrateur.
     * @return la liste de tous les appartements d'un immeuble auxquels un utilisateur a accès.
     * @throws IOException en cas d'erreur de sortie.
     * @throws TemplateException en cas d'erreur de FreeMarker.
     */
    public static String getListeAppart(int id, int personne, boolean admin) throws IOException, TemplateException {
        Configuration configuration = _FreeMarkerInitializer.getContext();

        Map<String, Object> input = new HashMap<>();

        input.put("appartements", AppartCore.getListeAppart(id, personne));
        input.put("admin", admin);

        Writer output = new StringWriter();
        Template template = configuration.getTemplate("appartements/appartements.ftl");
        template.setOutputEncoding("UTF-8");
        template.process(input, output);

        return output.toString();
    }

    /**
     * getAppart.
     * @param id l'identifiant de l'appartement.
     * @param admin si l'utilisateur est administrateur.
     * @return La page affichant les détails d'un appartement.
     * @throws IOException en cas d'erreur de sortie.
     * @throws TemplateException en cas d'erreur de FreeMarker.
     */
    public static String getAppart(int id, boolean admin) throws IOException, TemplateException{
        Configuration configuration = _FreeMarkerInitializer.getContext();

        Map<String, Object> input = new HashMap<>();

        input.put("admin", admin);
        input.put("appartement", AppartCore.getAppart(id));
        input.put("proprietaires", OccupationCore.getOccupations(id, 1));
        input.put("locataires", OccupationCore.getOccupations(id, 0));

        Writer output = new StringWriter();
        Template template = configuration.getTemplate("appartements/detailAppart.ftl");
        template.setOutputEncoding("UTF-8");
        template.process(input, output);

        return output.toString();
    }

    /**
     * getAdd.
     * @param id identifiant de l'immeuble.
     * @param admin si l'utilisateur est administrateur.
     * @return la page pour ajouter un appartement.
     * @throws IOException en cas d'erreur de sortie.
     * @throws TemplateException en cas d'erreur de FreeMarker.
     */
    public static String getAdd(int id, boolean admin) throws IOException, TemplateException {
        Configuration configuration = _FreeMarkerInitializer.getContext();

        Map<String, Object> input = new HashMap<>();

        input.put("admin", admin);
        input.put("id", id); //id de l'immeuble dans lequel on ajoute un appartement.

        Writer output = new StringWriter();
        Template template = configuration.getTemplate("appartements/appart-add.ftl");
        template.setOutputEncoding("UTF-8");
        template.process(input, output);

        return output.toString();
    }

    /**
     * getModif.
     * @param id identifiant de l'immeuble.
     * @param admin si l'utilisateur est administrateur.
     * @return la page pour modifier un appartement.
     * @throws IOException en cas d'erreur de sortie.
     * @throws TemplateException en cas d'erreur de FreeMarker.
     */
    public static String getModif(int id, boolean admin) throws IOException, TemplateException {
        Configuration configuration = _FreeMarkerInitializer.getContext();

        Map<String, Object> input = new HashMap<>();

        input.put("admin", admin);
        input.put("appart", AppartCore.getAppart(id)); //id de l'immeuble dans lequel on ajoute un appartement.

        Writer output = new StringWriter();
        Template template = configuration.getTemplate("appartements/appart-modif.ftl");
        template.setOutputEncoding("UTF-8");
        template.process(input, output);

        return output.toString();
    }

}