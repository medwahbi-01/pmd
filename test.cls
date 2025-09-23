public class VulnerableSSRFExample {
    public void sendRequest(String userEndpoint) {
        // Création de la requête HTTP
        HttpRequest req = new HttpRequest();
        
        // URL contrôlée par l'utilisateur -> risque SSRF
        req.setEndpoint(userEndpoint);
        req.setMethod('GET');
        
        Http http = new Http();
        HttpResponse res = http.send(req);
    }
}
