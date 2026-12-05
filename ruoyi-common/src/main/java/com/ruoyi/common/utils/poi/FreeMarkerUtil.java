package com.ruoyi.common.utils.poi;

import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.utils.StringUtils;
import freemarker.template.Configuration;
import freemarker.template.Template;
import freemarker.template.TemplateException;
import freemarker.template.TemplateExceptionHandler;
import org.apache.commons.io.IOUtils;

import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.util.Map;

public class FreeMarkerUtil {
    private static Configuration cfg = new Configuration(Configuration.VERSION_2_3_31);

    public static Configuration initFreemarker(){
        cfg.setDefaultEncoding("UTF-8");
        cfg.setTemplateExceptionHandler(TemplateExceptionHandler.RETHROW_HANDLER);

        return cfg;
    }

    public static Template loadTemplate(Configuration cfg, String data) throws IOException {
        String localPath = RuoYiConfig.getProfile();
        String fullPath = localPath + StringUtils.substringAfter(data, Constants.RESOURCE_PREFIX);
        String path = StringUtils.substringBeforeLast(fullPath, "/");
        String file = StringUtils.substringAfterLast(data, "/");

        cfg.setDirectoryForTemplateLoading(new File(path));
        Template template = cfg.getTemplate(file, "UTF-8");

        return template;
    }

    public static byte[] WriteData(Map<String, Object> dataMap, Template template) throws IOException, TemplateException {
        ByteArrayOutputStream fos = new ByteArrayOutputStream();
        Writer writer = new OutputStreamWriter(fos, "UTF-8");
        template.process(dataMap, writer);
        writer.flush();
        writer.close();
        fos.flush();
        fos.close();
        byte[] data = fos.toByteArray();

        return data;
    }

    public static void Export(HttpServletResponse response, byte[] data, String fileName) throws IOException {
        response.reset();
        response.setHeader("Content-Disposition", "attachment;filename=" + fileName);
        response.addHeader("Content-Length", "" + data.length);
        response.setContentType("application/octet-stream; charset=UTF-8");
        IOUtils.write(data, response.getOutputStream());
    }
}
