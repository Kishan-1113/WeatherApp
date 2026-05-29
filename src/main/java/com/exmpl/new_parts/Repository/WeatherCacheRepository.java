package com.exmpl.new_parts.Repository;

import com.exmpl.new_parts.Model.CachedWeather;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WeatherCacheRepository extends MongoRepository<CachedWeather, String> {
}
