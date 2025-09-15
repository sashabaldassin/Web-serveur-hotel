package com.uca.gui;

import com.uca.core.ImmeubleCore;
import com.uca.core.OccupationCore;
import com.uca.entity.ImmeubleEntity;
import freemarker.template.Configuration;
import freemarker.template.Template;
import freemarker.template.TemplateException;

import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StatistiqueGUI {

    /**
     * getStatGeneral.
     * @param admin si l'utilisateur est administrateur.
     * @return la page affichant les statistiques générales.
     * @throws IOException en cas d'erreur de sortie.
     * @throws TemplateException en cas d'erreur de FreeMarker.
     */
    public static String getStatGeneral(boolean admin) throws IOException, TemplateException {
        Configuration configuration = _FreeMarkerInitializer.getContext();

        Map<String, Object> input = new HashMap<>();
        input.put("admin", admin);
        input.put("louer", OccupationCore.statistiqueG());
        input.put("immeubles", ImmeubleCore.getAllImmeubles());
        input.put("statImmeuble", OccupationCore.statistiqueI((List<ImmeubleEntity>) input.get("immeubles")));

        Writer output = new StringWriter();
        Template template = configuration.getTemplate("immeubles/immeublesL.ftl");
        template.setOutputEncoding("UTF-8");
        template.process(input, output);

        return output.toString();
    }
}
