package com.uca.gui;

import com.uca.core.ImmeubleCore;
import com.uca.core.SyndicatCore;
import com.uca.entity.ImmeubleEntity;
import freemarker.template.Configuration;
import freemarker.template.Template;
import freemarker.template.TemplateException;

import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.util.HashMap;
import java.util.Map;

public class ImmeubleGUI {

    /**
     * getAllImmeubles.
     * @param admin si l'utilisateur est administrateur.
     * @return la liste de tous les immeubles.
     * @throws IOException en cas d'erreur de sortie.
     * @throws TemplateException en cas d'erreur de FreeMarker.
     */
    public static String getAllImmeubles(boolean admin) throws IOException, TemplateException {
        Configuration configuration = _FreeMarkerInitializer.getContext();

        Map<String, Object> input = new HashMap<>();

        input.put("admin", admin);
        input.put("immeubles", ImmeubleCore.getAllImmeubles());

        Writer output = new StringWriter();
        Template template = configuration.getTemplate("immeubles/immeublesL.ftl");
        template.setOutputEncoding("UTF-8");
        template.process(input, output);

        return output.toString();
    }


    /**
     * getPersonnesImmeubles.
     * @param personne l'utilisateur.
     * @param statut le statut de la personne.
     * @param admin si l'utilisateur est administrateur.
     * @return toutes les personnes d'un immeuble.
     * @throws IOException en cas d'erreur de sortie.
     * @throws TemplateException en cas d'erreur de FreeMarker.
     */
    public static String getPersonneImmeubles(int personne, int statut, boolean admin) throws IOException, TemplateException {
        Configuration configuration = _FreeMarkerInitializer.getContext();

        Map<String, Object> input = new HashMap<>();

        input.put("admin", admin);
        input.put("immeubles", ImmeubleCore.getPersonneImmeubles(personne, statut));

        Writer output = new StringWriter();
        Template template = configuration.getTemplate("immeubles/immeubles.ftl");
        template.setOutputEncoding("UTF-8");
        template.process(input, output);

        return output.toString();
    }


    /**
     * getDetailImmeuble.
     * @param id l'identifiant d'un immeuble.
     * @param admin si l'utilisateur est administrateur.
     * @return les détails d'un immeuble.
     * @throws IOException en cas d'erreur de sortie.
     * @throws TemplateException en cas d'erreur de FreeMarker.
     */
    public static String getDetailImmeuble(int id, boolean admin) throws IOException, TemplateException {
        Configuration configuration = _FreeMarkerInitializer.getContext();

        Map<String, Object> input = new HashMap<>();

        input.put("admin", admin);
        input.put("immeuble", ImmeubleCore.getDetailImmeuble(id));

        Writer output = new StringWriter();
        Template template = configuration.getTemplate("immeubles/detailImmeuble.ftl");
        template.setOutputEncoding("UTF-8");
        template.process(input, output);

        return output.toString();
    }

    /**
     * getMofif.
     * @param immeuble l'immeuble qui est à modifier.
     * @param admin si l'utilisateur est administrateur.
     * @return La page pour modifier un immeuble.
     * @throws IOException en cas d'erreur de sortie.
     * @throws TemplateException en cas d'erreur de FreeMarker.
     */
    public static String getModif(ImmeubleEntity immeuble, boolean admin) throws IOException, TemplateException {
        Configuration configuration = _FreeMarkerInitializer.getContext();

        Map<String, Object> input = new HashMap<>();

        input.put("admin", admin);
        input.put("immeuble", immeuble);
        input.put("syndicats", SyndicatCore.getAllSyndicats());

        Writer output = new StringWriter();
        Template template = configuration.getTemplate("immeubles/immeuble-modif.ftl");
        template.setOutputEncoding("UTF-8");
        template.process(input, output);

        return output.toString();
    }

    /**
     * getAdd.
     * @param admin si l'utilisateur est administrateur.
     * @return la page pour ajouter un immeuble.
     * @throws IOException en cas d'erreur de sortie.
     * @throws TemplateException en cas d'erreur de FreeMarker.
     */
    public static String getAdd(boolean admin) throws IOException, TemplateException {
        Configuration configuration = _FreeMarkerInitializer.getContext();

        Map<String, Object> input = new HashMap<>();

        input.put("admin", admin);
        input.put("syndicats", SyndicatCore.getAllSyndicats());

        Writer output = new StringWriter();
        Template template = configuration.getTemplate("immeubles/immeuble-add.ftl");
        template.setOutputEncoding("UTF-8");
        template.process(input, output);

        return output.toString();
    }
}
