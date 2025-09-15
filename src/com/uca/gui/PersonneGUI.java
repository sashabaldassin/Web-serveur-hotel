package com.uca.gui;

import com.uca.core.AppartCore;
import com.uca.core.PersonneCore;
import freemarker.template.Configuration;
import freemarker.template.Template;
import freemarker.template.TemplateException;

import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.util.HashMap;
import java.util.Map;

public class PersonneGUI {

    /**
     * getAllPersonnes
     * @param admin si l'utilisateur est administrateur.
     * @return la liste de toutes les personnes.
     * @throws IOException en cas d'erreur de sortie.
     * @throws TemplateException en cas d'erreur de génération du FreeMarker.
     */
    public static String getAllPersonnes(boolean admin) throws IOException, TemplateException {
        Configuration configuration = _FreeMarkerInitializer.getContext();

        Map<String, Object> input = new HashMap<>();

        input.put("admin", admin);
        input.put("personnes", PersonneCore.getAllPersonnes());

        Writer output = new StringWriter();
        Template template = configuration.getTemplate("personnes/personnes.ftl");
        template.setOutputEncoding("UTF-8");
        template.process(input, output);

        return output.toString();
    }


    /**
     * getCompte.
     * @param personne l'utilisateur.
     * @param admin si l'utilisateur est administrateur.
     * @return le compte de la personne.
     * @throws IOException en cas d'erreur de sortie.
     * @throws TemplateException en cas d'erreur de génération du ftl.
     */
    public static String getCompte(int personne, boolean admin) throws IOException, TemplateException {
        Configuration configuration = _FreeMarkerInitializer.getContext();

        Map<String, Object> input = new HashMap<>();

        input.put("admin", admin);
        input.put("personne", PersonneCore.getCompte(personne));
        Writer output = new StringWriter();
        Template template = configuration.getTemplate("personnes/identite.ftl");
        template.setOutputEncoding("UTF-8");
        template.process(input, output);

        return output.toString();
    }


    /**
     * getCompteModif.
     * @param personne l'utilisateur.
     * @param admin si l'utilisateur est administrateur.
     * @return le formulaire pour modifier le compte de l'utilisateur.
     * @throws IOException en cas d'erreur de sortie.
     * @throws TemplateException en cas d'erreur de génération du FreeMarker.
     */
    public static String getCompteModif(int personne, boolean admin) throws IOException, TemplateException {
        Configuration configuration = _FreeMarkerInitializer.getContext();

        Map<String, Object> input = new HashMap<>();

        input.put("admin", admin);
        input.put("personne", PersonneCore.getCompte(personne));

        Writer output = new StringWriter();
        Template template = configuration.getTemplate("personnes/identite-modif.ftl");
        template.setOutputEncoding("UTF-8");
        template.process(input, output);

        return output.toString();
    }

    /**
     * addPersonne.
     * @param admin si l'utilisateur est administrateur.
     * @return la page pour inscrire une personne.
     * @throws IOException en cas d'erreur de sortie.
     * @throws TemplateException en cas d'erreur de FreeMarker.
     */
    public static String addPersonne(boolean admin) throws IOException, TemplateException {
        Configuration configuration = _FreeMarkerInitializer.getContext();

        Map<String, Object> input = new HashMap<>();

        input.put("admin", admin);
        input.put("appartements", AppartCore.getAllApparts());

        Writer output = new StringWriter();
        Template template = configuration.getTemplate("inscription/inscription.ftl");
        template.setOutputEncoding("UTF-8");
        template.process(input, output);

        return output.toString();
    }
}
