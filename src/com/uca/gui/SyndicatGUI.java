package com.uca.gui;

import com.uca.core.PersonneCore;
import com.uca.core.SyndicatCore;
import com.uca.entity.SyndicatEntity;
import freemarker.template.Configuration;
import freemarker.template.Template;
import freemarker.template.TemplateException;

import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.util.HashMap;
import java.util.Map;

public class SyndicatGUI {

    /**
     * getAllSyndicats.
     * @param admin si l'utilisateur est administrateur.
     * @return la page affichant tous les syndicats.
     * @throws IOException en cas d'erreur de sortie.
     * @throws TemplateException en cas d'erreur de FreeMarker.
     */
    public static String getAllSyndicats(boolean admin) throws IOException, TemplateException {
        Configuration configuration = _FreeMarkerInitializer.getContext();

        Map<String, Object> input = new HashMap<>();

        input.put("admin", admin);
        input.put("syndicats", SyndicatCore.getAllSyndicats());

        Writer output = new StringWriter();
        Template template = configuration.getTemplate("syndicats/syndicats.ftl");
        template.setOutputEncoding("UTF-8");
        template.process(input, output);

        return output.toString();
    }

    /**
     * getSyndicat.
     * @param id l'identifiant du syndicat.
     * @param admin si l'utilisateur est administrateur.
     * @return La page affichant les détails d'un syndicat.
     * @throws IOException en cas d'erreur de sortie.
     * @throws TemplateException en cas d'erreur de FreeMarker.
     */
    public static String getSyndicat(int id, boolean admin) throws IOException, TemplateException {
        Configuration configuration = _FreeMarkerInitializer.getContext();

        Map<String, Object> input = new HashMap<>();

        input.put("admin", admin);
        input.put("syndicat", SyndicatCore.getSyndicat(id));

        Writer output = new StringWriter();
        Template template = configuration.getTemplate("syndicats/detailSyndicat.ftl");
        template.setOutputEncoding("UTF-8");
        template.process(input, output);

        return output.toString();
    }

    /**
     * getAdd.
     * @param admin si l'utilisateur est administrateur.
     * @return la page pour ajouter un syndicat.
     * @throws IOException en cas d'erreur de sortie.
     * @throws TemplateException en cas d'erreur de FreeMarker.
     */
    public static String getAdd(boolean admin) throws IOException, TemplateException {
        Configuration configuration = _FreeMarkerInitializer.getContext();

        Map<String, Object> input = new HashMap<>();

        input.put("admin", admin);
        input.put("personnes", PersonneCore.getAllPersonnes());

        Writer output = new StringWriter();
        Template template = configuration.getTemplate("syndicats/syndicat-add.ftl");
        template.setOutputEncoding("UTF-8");
        template.process(input, output);

        return output.toString();
    }


    /**
     * getModif.
     * @param syndic le syndicat.
     * @return le formulaire pour modifier un syndicat.
     * @throws IOException en cas d'erreur de sortie.
     * @throws TemplateException en cas d'erreur de génération du FreeMarker.
     */
    public static String getModif(SyndicatEntity syndic, boolean admin) throws IOException, TemplateException {
        Configuration configuration = _FreeMarkerInitializer.getContext();

        Map<String, Object> input = new HashMap<>();

        input.put("admin", admin);
        input.put("syndicat", syndic);
        input.put("personnes", PersonneCore.getAllPersonnes());

        Writer output = new StringWriter();
        Template template = configuration.getTemplate("syndicats/syndicat-modif.ftl");
        template.setOutputEncoding("UTF-8");
        template.process(input, output);

        return output.toString();
    }

}
