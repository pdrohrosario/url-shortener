package rosario.url_shortener.application.ports.output;

import rosario.url_shortener.domain.url.UrlMapping;

public interface SaveUrlMappingPort {
    UrlMapping execute(UrlMapping urlMapping);
}
